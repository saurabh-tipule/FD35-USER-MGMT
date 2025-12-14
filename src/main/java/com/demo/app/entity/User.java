package com.demo.app.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String firstName;
	private String lastName;

	@Column(unique = true)
	private String email;

	private String password;

	private String gender;
	private LocalDate birthDate;
	private String phone;

	private String country;
	private String state;
	private String city;

	private String status; // LOCKED / UNLOCKED

	private LocalDate createdDate;

	private LocalDate updatedDate;

}
