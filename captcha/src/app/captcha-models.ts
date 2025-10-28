export interface CaptchaResponseDto {
  captchaId: string;
  captchaImageBase64: string;
}

export interface CaptchaRequestDto {
  captchaId: string;
  userAnswer: string;
}

export interface ValidationResponse {
  isValid: boolean;
}
