# 🛡️ Aplicación de Verificación CAPTCHA (Spring Boot + Angular)

Este proyecto implementa un sistema de verificación CAPTCHA personalizado diseñado para ser resistente a bots básicos de reconocimiento óptico, utilizando un backend robusto con Spring Boot y un frontend moderno con Angular.

El CAPTCHA utiliza manipulación avanzada de imágenes (distorsión por onda, ruido denso y superposición de caracteres) en el lado del servidor (Spring) para generar imágenes complejas. Los códigos válidos se gestionan con una caché de Caffeine con expiración (TTL de 5 minutos) para garantizar la seguridad y evitar la acumulación de datos.

---

## 🚀 Despliegue Rápido y Puesta en Marcha

Sigue estos pasos para levantar el backend y el frontend.

### 1. Requisitos Previos

Asegúrate de tener instalados los siguientes entornos:

- **Java Development Kit (JDK) 17+** (Para Spring Boot 3)
- **Maven** o **Gradle** (Herramienta de compilación)
- **Node.js y npm** (Para Angular)
- **Angular CLI** (`npm install -g @angular/cli`)

### 2. Configuración del Backend (Spring Boot)

Dirígete al directorio `backend/` y consulta el `README_BACKEND.md` para más detalles sobre las dependencias.

1.  **Compilar y Ejecutar:**
    ```bash
    cd backend
    ./mvnw clean install
    ./mvnw spring-boot:run
    # O para Gradle: ./gradlew bootRun
    ```
2.  **Verificación:** El servidor se iniciará en `http://localhost:8080`.

### 3. Configuración del Frontend (Angular)

Dirígete al directorio `frontend/` y consulta el `README_FRONTEND.md` para detalles específicos.

1.  **Instalar Dependencias:**
    ```bash
    cd frontend
    npm install
    ```
2.  **Ejecutar la Aplicación:**
    ```bash
    ng serve --open
    ```
3.  **Verificación:** La aplicación se abrirá en tu navegador, generalmente en `http://localhost:4200`.

---

## 🧪 Pruebas de Funcionalidad

Una vez que ambos servidores estén corriendo:

1.  Abre el navegador en la URL del frontend (`http://localhost:4200`).
2.  Verás la imagen del CAPTCHA generada dinámicamente.
3.  Introduce el código que aparece en la imagen en el campo de texto y haz clic en "Verificar".
4.  Si el código es correcto, recibirás el mensaje de validación exitosa.

**Nota de Seguridad:** El código del CAPTCHA expira a los 5 minutos de ser generado. Si la validación falla con el mensaje "Código incorrecto", intenta recargar el Captcha con el botón 🔄.
