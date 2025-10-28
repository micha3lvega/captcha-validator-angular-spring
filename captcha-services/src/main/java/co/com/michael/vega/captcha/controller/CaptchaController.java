package co.com.michael.vega.captcha.controller;

import java.util.Base64;
import java.util.UUID;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.michael.vega.captcha.config.CacheConfig;
import co.com.michael.vega.captcha.dto.CaptchaRequest;
import co.com.michael.vega.captcha.dto.CaptchaResponse;
import co.com.michael.vega.captcha.services.CaptchaService;

@CrossOrigin
@RestController
@RequestMapping("/api/captcha")
public class CaptchaController {

	private final CaptchaService captchaService;
	private final Cache captchaCache;

	public CaptchaController(final CaptchaService captchaService, final CacheManager cacheManager) {
		this.captchaService = captchaService;

		final var cache = cacheManager.getCache(CacheConfig.CAPTCHA_CACHE);
		if (cache == null) {
			throw new IllegalStateException(
					"La caché " + CacheConfig.CAPTCHA_CACHE + " no pudo ser inicializada por el CacheManager.");
		}
		this.captchaCache = cache;
	}

	@GetMapping("/generate")
	public CaptchaResponse generate() throws Exception {
		// 1. Generar código e imagen
		final var result = captchaService.generateCaptcha();

		// 2. Crear ID único y almacenarlo temporalmente
		final var captchaId = UUID.randomUUID().toString();
		// Almacena: Clave = captchaId, Valor = código correcto
		this.captchaCache.put(captchaId, result.getCode());

		// 3. Devolver la imagen y el ID
		final var base64Image = Base64.getEncoder().encodeToString(result.getImageBytes());

		return new CaptchaResponse(captchaId, base64Image);
	}

	@PostMapping("/validate")
	public boolean validate(@RequestBody final CaptchaRequest request) {
		// 1. Obtener el código correcto de la caché
		final var correctCode = captchaCache.get(request.getCaptchaId(), String.class);

		// 2. Validar
		if (correctCode == null) {
			// El ID no existe o expiró
			return false;
		}

		// 3. Comparar la respuesta del usuario
		final var isValid = correctCode.equalsIgnoreCase(request.getUserAnswer());

		// 4. Si es válido, ELIMINAR el código de la caché (un solo uso)
		if (isValid) {
			captchaCache.evict(request.getCaptchaId());
		}

		return isValid;
	}
}