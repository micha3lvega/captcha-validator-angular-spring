package co.com.michael.vega.captcha.config;

import java.util.concurrent.TimeUnit;

import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.github.benmanes.caffeine.cache.Caffeine;

@Configuration
public class CacheConfig {

	public static final String CAPTCHA_CACHE = "captchaStore";

	@Bean
	CacheManager cacheManager() {
		final var cacheManager = new CaffeineCacheManager();

		// Define la política de la caché del Captcha
		cacheManager.setCaffeine(Caffeine.newBuilder()
				// Elimina la entrada después de 5 minutos de haber sido creada
				.expireAfterWrite(5, TimeUnit.MINUTES)
				// Capacidad máxima de la caché
				.maximumSize(1000));
		cacheManager.setCacheNames(java.util.Collections.singletonList(CAPTCHA_CACHE));
		return cacheManager;
	}
}
