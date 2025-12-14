package com.demo.app.controller;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.app.dto.LoginRequest;
import com.demo.app.dto.UnlockRequest;
import com.demo.app.dto.UserRegisterRequest;
import com.demo.app.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService service;

	@PostMapping(value = "/register")
	public ResponseEntity<String> register(@Valid @RequestBody UserRegisterRequest requestdto ) {
		return service.registerUser(requestdto);
	}

	@PostMapping("/unlock")
	public ResponseEntity<String> unlock(@Valid @RequestBody UnlockRequest req) {
		return service.unlockAccount(req);
	}
    
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequest req) {
		return service.loginAccount(req);
	}
	
	
	@GetMapping("/forget")
	public ResponseEntity<String> forget(@RequestParam String email) {
	    return service.forgetPassword(email);
	}

}
