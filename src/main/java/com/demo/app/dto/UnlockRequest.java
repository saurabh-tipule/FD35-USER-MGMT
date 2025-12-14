package com.demo.app.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class UnlockRequest {
  
	@Email(message="Email not valid")
	@NotBlank(message="Email required")
	private String email;
	
	@NotBlank(message="Temporary password required")
	private String tempPwd;
	
	@NotBlank(message="New password required")
	@Size(min=6,message="Password must be at leat 6 chars")
	private String newPwd;
	
	@NotBlank(message="Confrim password required")
	private String confrimPwd;
}
