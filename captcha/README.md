Este archivo se enfoca en el desarrollo y las dependencias de Angular.

````markdown
# 💻 Frontend: Interfaz de Usuario (Angular 20+)

Este módulo provee la interfaz para mostrar el CAPTCHA, capturar la respuesta del usuario y comunicarse con el backend de Spring Boot.

## 📦 Tecnologías Clave

- **Angular (Versión Reciente):** Usando el enfoque de _Standalone Components_.
- **TypeScript y RxJS:** Para la gestión de la lógica y llamadas asíncronas.
- **HttpClient:** Para la comunicación RESTful con el backend.

## 🏗️ Estructura del Frontend

- **`app.config.ts`:** Registra el proveedor global `provideHttpClient()` para permitir llamadas HTTP.
- **`CaptchaService`:** Contiene la lógica de comunicación HTTP para los endpoints `/generate` y `/validate`.
- **`CaptchaComponent`:** Componente principal que:
  - Muestra la imagen Base64 recibida.
  - Maneja el estado de carga (`isLoading`).
  - Usa `[(ngModel)]` para capturar la respuesta del usuario.
  - Almacena el `captchaId` generado.

## ⚙️ Uso del Componente

El componente `<app-captcha>` es _standalone_ y se importa directamente en el `AppComponent`.

**Ejemplo de uso en `app.html`:**

```html
<div class="main-content">
  <h1>Mi Aplicación Segura</h1>
  <app-captcha></app-captcha>
</div>
```
````
