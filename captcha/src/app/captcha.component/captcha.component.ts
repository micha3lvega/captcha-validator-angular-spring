import { Component, inject, OnInit } from '@angular/core';
import { CaptchaService } from '../captcha.service';
import { CaptchaResponseDto, CaptchaRequestDto } from './../captcha-models';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-captcha',
  imports: [FormsModule, CommonModule],
  templateUrl: './captcha.component.html',
  styleUrl: './captcha.component.css',
})
export class CaptchaComponent implements OnInit {
  private readonly captchaService = inject(CaptchaService);

  // Almacenamiento
  captchaData: CaptchaResponseDto | null = null;
  userAnswer: string = '';

  // Estado
  validationMessage: string = '';
  isLoading: boolean = false;

  constructor() {}

  ngOnInit(): void {
    this.loadNewCaptcha();
  }

  /**
   * Carga una nueva imagen y ID desde el backend.
   */
  loadNewCaptcha(): void {
    this.isLoading = true;
    this.userAnswer = '';
    this.validationMessage = 'Cargando...';

    this.captchaService.generateCaptcha().subscribe({
      next: (data) => {
        this.captchaData = data;
        this.validationMessage = 'Introduce el código de la imagen.';
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error al generar captcha:', err);
        this.validationMessage = 'Error al cargar el Captcha.';
        this.isLoading = false;
      },
    });
  }

  /**
   * Valida la respuesta del usuario.
   */
  submitCaptcha(): void {
    if (!this.captchaData || !this.userAnswer) {
      this.validationMessage = 'Faltan datos.';
      return;
    }

    const request: CaptchaRequestDto = {
      captchaId: this.captchaData.captchaId,
      userAnswer: this.userAnswer,
    };

    this.isLoading = true;
    this.validationMessage = 'Validando...';

    this.captchaService.validateCaptcha(request).subscribe({
      next: (isValid) => {
        this.isLoading = false;
        if (isValid) {
          this.validationMessage = '✅ ¡Validación exitosa! ';
          // Opcional: Deshabilita el formulario principal o navega
        } else {
          this.validationMessage = '❌ Código incorrecto. Intenta de nuevo.';
          this.loadNewCaptcha(); // Cargar nuevo captcha para un reintento
        }
      },
      error: (err) => {
        console.error('Error de validación:', err);
        this.validationMessage = 'Error de conexión al validar.';
        this.isLoading = false;
      },
    });
  }
}
