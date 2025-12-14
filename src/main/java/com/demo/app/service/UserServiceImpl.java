package com.demo.app.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.UUID;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.demo.app.dto.LoginRequest;
import com.demo.app.dto.UnlockRequest;
import com.demo.app.dto.UserRegisterRequest;
import com.demo.app.entity.User;
import com.demo.app.enums.AccountStatus;
import com.demo.app.exception.UserAlreadyExistsException;
import com.demo.app.repository.UserRepository;
import com.demo.app.util.Emailutil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository repo;
	private final ModelMapper modelMapper;
	private final Emailutil emailutil;

	@Override
	public ResponseEntity<String> registerUser(UserRegisterRequest req) {

		log.info("Register request: {}", req.getEmail());

		if (!repo.existsByEmail(req.getEmail())) {

			User user = modelMapper.map(req, User.class);
			user.setPassword(generatePassword());
			user.setStatus(String.valueOf(AccountStatus.LOCKED));
			User dbuser = repo.save(user);

			String emailTemplate = readbodyFromTemplate(dbuser, "user-registration-success.txt");

			emailutil.sendMail(dbuser.getEmail(), "Welcome to Our Platform – Registration Successful", emailTemplate);

			log.info("Registration mail sent → {}", dbuser.getEmail());

			return ResponseEntity.status(HttpStatus.CREATED)
					.body("Registration successful. Temp password sent to email.");
		}

		throw new UserAlreadyExistsException("User is already exist with given email :" + req.getEmail());

	}

	private String readbodyFromTemplate(User user, String fileName) {
		try {

			StringBuffer sb = new StringBuffer();

			FileReader fr = new FileReader(fileName);

			BufferedReader br = new BufferedReader(fr);

			String msg = br.readLine();

			while (msg != null) {
				sb.append(msg);
				msg = br.readLine();
			}

			String template = sb.toString();

			template.replace("{{FIRST_NAME}}", user.getFirstName());
			template.replace("{{FULL_NAME}}", user.getFirstName() + " " + user.getLastName());
			template.replace("{{USER_NAME}}", user.getEmail());
			template.replace("{{PASS_WORD}}", user.getPassword());
			template.replace("{{PHONE_NO}}", user.getPhone());
			template.replace("{{REGISTERED_DATE}}", String.valueOf(user.getCreatedDate()));

			return template;

		} catch (IOException e) {

		}
		return null;
	}

	private String generatePassword() {
		return UUID.randomUUID().toString().substring(0, 8);
	}

	@Override
	public ResponseEntity<String> unlockAccount(@Valid UnlockRequest req) {

		log.info("Unlock Account ->{}", req.getEmail());

		User user = repo.findByEmailAndPassword(req.getEmail(), req.getTempPwd()).get();

		if (user != null) {
			if (req.getNewPwd().equals(req.getConfrimPwd())) 
			{
				user.setPassword(req.getNewPwd());
				user.setStatus(String.valueOf(AccountStatus.UNLOCKED));
				User dbuser = repo.save(user);
				
				//readbodyFromTemplate(dbuser,);
	
				//TODO
			//	sendMail(user.getEmail(), "Account Unlocked",
				//"Login Credentials:\n" + "Username:" + user.getEmail() + "\nPassword:" + user.getPassword());

				return ResponseEntity.ok("Account Unlocked Successfully.");
			}
			// TODO throw  

		}
		//TODO throw
	}

	@Override
	public ResponseEntity<String> loginAccount(@Valid LoginRequest req) {

		log.info("Login Attempt -> {}", req.getEmail());

		User dbuser = repo.findByEmailAndPassword(req.getEmail(), req.getPassword()).get();

		if (dbuser != null) {
			if (dbuser.getStatus().equals(String.valueOf(AccountStatus.UNLOCKED))) {
				sendMail(user.getEmail(), "Login Successful",
						"Hello" + user.getFirstName() + ", You Logged In Successful.");
				return ResponseEntity.ok("Login Successful.");
			}

			// TODO :
		}

		// TODO :
	}

	@Override
	public ResponseEntity<String> forgetPassword(String email) {

		log.info("Forgrt Password -> {}", email);

		User user1 = repo.findByEmail(email).orElse(null);

		if (user1 == null)
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email Not Found.");

		sendMail(user1.getEmail(), "Account Crendential",
				"Username:" + user1.getEmail() + "\nPassword :" + user1.getPassword());
		return ResponseEntity.ok("Password sent to register email.");
	}

}