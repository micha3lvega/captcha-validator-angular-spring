package co.com.michael.vega.captcha.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaRequest implements Serializable {

	private static final long serialVersionUID = 5859691216103953490L;

	private String captchaId;
	private String userAnswer;
}
