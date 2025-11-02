package com.ecommerce.notification.pojo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Notification {
	
	@NotBlank(message = "Recipent email cannot be null or empty")
	private String toEmail;
	private String subject;
	private String body; 
	private String ccEmail;

}
