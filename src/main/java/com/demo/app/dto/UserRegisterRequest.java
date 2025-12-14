package com.demo.app.dto;

import java.time.LocalDate;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class UserRegisterRequest {

	@NotBlank(message = "First Name is required")
	@Size(min = 3, max = 30, message = "First Name must be 3-30 characters")
	private String firstName;

	@NotBlank(message = "Last Name is required")
	@Size(min = 3, max = 30, message = "Last Name must be 3-30 characters")
	private String lastName;

	@Email(message = "Invalid email address")
	@NotBlank(message = "Email is required")
	private String email;

	@Pattern(regexp = "^[0-9]{10}$", message = "mobile number must be excat 10 digit")
	private String phoneNo;

	@NotBlank(message = "Gender is required")
	private String gender;

	@Past(message = "Birth date must be in the past")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthDate;

	@NotBlank(message = "Country is required")
	private String country;

	@NotBlank(message = "Country is required")
	private String city;

	@NotBlank(message = "Country is required")
	private String state;
}
