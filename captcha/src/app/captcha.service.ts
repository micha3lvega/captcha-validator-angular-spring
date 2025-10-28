import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CaptchaResponseDto, CaptchaRequestDto } from './captcha-models';

@Injectable({
  providedIn: 'root',
})
export class CaptchaService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/api/captcha';

  /**
   * Obtiene la imagen del captcha codificada en Base64 y su ID.
   */
  generateCaptcha(): Observable<CaptchaResponseDto> {
    return this.http.get<CaptchaResponseDto>(`${this.baseUrl}/generate`);
  }

  /**
   * Envía la respuesta del usuario y el ID para la validación.
   */
  validateCaptcha(request: CaptchaRequestDto): Observable<boolean> {
    return this.http.post<boolean>(`${this.baseUrl}/validate`, request);
  }
}
