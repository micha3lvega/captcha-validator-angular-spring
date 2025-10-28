import { Component, signal } from '@angular/core';
import { CaptchaComponent } from './captcha.component/captcha.component';

@Component({
  selector: 'app-root',
  imports: [CaptchaComponent],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  protected readonly title = signal('captcha');
}
