package co.com.michael.vega.captcha.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaResult implements Serializable {
	private static final long serialVersionUID = -2991431536242214272L;
	private String code;
	private byte[] imageBytes;
}
