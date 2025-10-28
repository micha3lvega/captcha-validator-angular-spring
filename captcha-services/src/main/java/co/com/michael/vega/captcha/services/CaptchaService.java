package co.com.michael.vega.captcha.services;

import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.michael.vega.captcha.dto.CaptchaResult;

@Service
@RestController
public class CaptchaService {

	// Configuración básica del Captcha
	private static final int WIDTH = 200;
	private static final int HEIGHT = 60;
	private static final int CODE_LENGTH = 6;
	private static final String CHARACTERS = "123456789ABCDEFGHJKLMNPQRSTUVWXYZ"; // Caracteres sin ambigüedades

	private final Random random = new Random();

	/**
	 * Genera un código Captcha y su imagen correspondiente.
	 *
	 * @return Objeto que contiene el código generado y la imagen en bytes.
	 */
	@GetMapping
	public CaptchaResult generateCaptcha() throws IOException {
		final var code = generateRandomCode();
		final var imageBytes = createImage(code);

		return new CaptchaResult(code, imageBytes);
	}

	/**
	 * Genera una cadena aleatoria de longitud fija.
	 */
	private String generateRandomCode() {
		final var sb = new StringBuilder(CODE_LENGTH);
		for (var i = 0; i < CODE_LENGTH; i++) {
			final var index = random.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(index));
		}
		return sb.toString();
	}

	/**
	 * Dibuja el código Captcha en una imagen, aplica distorsiones y luego aplica la
	 * onda.
	 */
	private byte[] createImage(final String code) throws IOException {
		// 1. Crear la imagen y dibujar el contenido (texto y ruido)
		final var image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
		final var g2d = image.createGraphics();

		// [CÓDIGO DE DIBUJO DE FONDO, TEXTO CON ROTACIÓN Y LÍNEAS DE RUIDO - NO CAMBIA]

		// Fondo blanco (o de color suave)
		g2d.setColor(Color.WHITE);
		g2d.fillRect(0, 0, WIDTH, HEIGHT);

		// 2. Dibujar el texto con distorsión
		g2d.setFont(new Font("Arial", Font.BOLD, 40));

		for (var i = 0; i < code.length(); i++) {
			// ... (código de dibujo de caracteres, rotación, etc., es el mismo)
			final var charToDraw = code.charAt(i);

			g2d.setColor(new Color(random.nextInt(150), random.nextInt(150), random.nextInt(150)));
			final var x = 20 + i * 25 + random.nextInt(5) - 2;
			final var y = 40 + random.nextInt(10) - 5;
			final var rotation = (random.nextDouble() - 0.5) * 0.4;
			g2d.rotate(rotation, x, y);

			g2d.drawString(String.valueOf(charToDraw), x, y);

			g2d.rotate(-rotation, x, y);
		}

		// 3. Añadir líneas de ruido
		g2d.setPaint(new Color(150, 150, 150, 100));
		for (var i = 0; i < 4; i++) {
			final var x1 = random.nextInt(WIDTH / 4);
			final var y1 = random.nextInt(HEIGHT);
			final var x2 = WIDTH - random.nextInt(WIDTH / 4);
			final var y2 = random.nextInt(HEIGHT);
			g2d.drawLine(x1, y1, x2, y2);
		}

		// 4. Añadir puntos de ruido
		for (var i = 0; i < 50; i++) {
			final var x = random.nextInt(WIDTH);
			final var y = random.nextInt(HEIGHT);
			g2d.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
			g2d.drawOval(x, y, 1, 1);
		}

		g2d.dispose();

		// 5. APLICAR DISTORSIÓN POR ONDA
		final var distortedImage = applyWaveDistortion(image);

		// 6. Convertir la imagen distorsionada a bytes PNG
		final var bao = new ByteArrayOutputStream();
		ImageIO.write(distortedImage, "png", bao);
		return bao.toByteArray();
	}

	/**
	 * Aplica un efecto de distorsión de onda (simulación de 'vidrio' o 'agua').
	 */
	private BufferedImage applyWaveDistortion(final BufferedImage originalImage) {
		final var destImage = new BufferedImage(WIDTH, HEIGHT, originalImage.getType());

		// Parámetros de la onda (ajustar para mayor/menor distorsión)
		final var period = random.nextDouble() * 15 + 15; // Frecuencia de la onda (15 a 30)
		final var amplitude = random.nextDouble() * 3 + 3; // Amplitud (fuerza del desplazamiento)

		for (var y = 0; y < HEIGHT; y++) {
			for (var x = 0; x < WIDTH; x++) {

				// Cálculo de la distorsión horizontal (coseno)
				// Esto simula una onda que viaja verticalmente
				final var dx = amplitude * Math.sin(y / period);

				// Las coordenadas de origen (x, y) son desplazadas por la onda (dx, dy)
				final var sourceX = (int) (x + dx);
				final var sourceY = y; // Podrías añadir también una distorsión vertical aquí si lo deseas.

				// Asegurar que las coordenadas de origen estén dentro de los límites
				if (sourceX >= 0 && sourceX < WIDTH) {
					// Obtener el color del píxel de la posición distorsionada
					final var color = originalImage.getRGB(sourceX, sourceY);

					// Asignar el color al píxel de la imagen de destino
					destImage.setRGB(x, y, color);
				} else {
					// Si el píxel distorsionado cae fuera, se usa el color del fondo (blanco)
					destImage.setRGB(x, y, Color.WHITE.getRGB());
				}
			}
		}
		return destImage;
	}
}