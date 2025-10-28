package co.com.michael.vega.captcha.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaResponse implements Serializable {

	private static final long serialVersionUID = -4220681945326673477L;

	private String captchaId;
	private String captchaImageBase64;
}
