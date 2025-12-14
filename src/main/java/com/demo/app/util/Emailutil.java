package com.demo.app.util;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Component
@Data
@RequiredArgsConstructor
public class Emailutil {

	private final JavaMailSender mailSender;

	public void sendMail(String to, String subject, String emailtemplate) {

		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setTo(to);
		mail.setSubject(subject);
		mail.setText(emailtemplate);

		mailSender.send(mail);
	}

}
