package com.demo.app.service;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;

import com.demo.app.dto.LoginRequest;
import com.demo.app.dto.UnlockRequest;
import com.demo.app.dto.UserRegisterRequest;

public interface UserService {

	ResponseEntity<String> registerUser(@Valid UserRegisterRequest req);

	ResponseEntity<String> unlockAccount(@Valid UnlockRequest req);

	ResponseEntity<String> loginAccount(@Valid LoginRequest req);

	ResponseEntity<String> forgetPassword(String email);

}
