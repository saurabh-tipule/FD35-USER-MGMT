package com.demo.app.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class LoginRequest {
    
	@Email(message = "Invalid email")
	@NotBlank(message = "Username required")
	private String email;

	@NotBlank(message = "Password required")
	private String password;
}
