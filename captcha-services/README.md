# ⚙️ Backend: Servicio de Generación y Validación CAPTCHA (Spring Boot 3)

Este módulo implementa la lógica de generación de imágenes CAPTCHA y su gestión de validación temporal.

## 📦 Tecnologías Clave

- **Spring Boot 3.x:** Framework principal.
- **Java 17+**
- **Graphics2D (JDK):** Utilizado para la manipulación de imágenes (dibujo de texto, rotación, ruido y distorsión por onda).
- **Caffeine Cache:** Usado como mecanismo de almacenamiento **en memoria** para los códigos CAPTCHA generados, con un **Tiempo de Vida (TTL) de 5 minutos**.

## 🚀 Endpoints de la API

La API se encuentra bajo la base `/api/captcha`.

| Método | Endpoint    | Descripción                                                                                                      | DTOs (Clases)             |
| :----- | :---------- | :--------------------------------------------------------------------------------------------------------------- | :------------------------ |
| `GET`  | `/generate` | Genera una nueva imagen CAPTCHA (Base64), la almacena en caché y devuelve su ID único.                           | Salida: `CaptchaResponse` |
| `POST` | `/validate` | Valida la respuesta del usuario con el código almacenado en caché. Elimina el código tras la validación exitosa. | Entrada: `CaptchaRequest` |

## 📐 Estructura y Lógica

- **`CaptchaService`:** Contiene la lógica pura de negocio: generación de código aleatorio y manipulación de la imagen con `Graphics2D` (distorsión, ruido, superposición).
- **`CaptchaController`:** Actúa como la capa web. Maneja la petición HTTP, genera el `captchaId` único y gestiona el almacenamiento/expulsión del código en la caché de Caffeine.
- **`CacheConfig`:** Define el bean `CacheManager` y la política de expiración de 5 minutos para el almacenamiento de los códigos.

## ⚠️ Configuración de CORS

Para permitir que el frontend de Angular (`http://localhost:4200`) pueda consumir esta API, se debe configurar CORS en una clase de configuración o directamente en el `CaptchaController`.

**(Ejemplo usando una configuración global)**

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:4200") // URL de tu frontend Angular
                .allowedMethods("GET", "POST")
                .allowCredentials(true);
    }
}
```
