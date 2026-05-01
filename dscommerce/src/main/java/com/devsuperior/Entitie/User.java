package com.devsuperior.Entitie;

import java.time.LocalDate;

public class User {
	
	private Long id;
	private String name;
	private String email;
	private String phone;
	private LocalDate birhDate;
	private String password;
	
	public  User() {
		
	}
	
	public User(Long id, String name,String email, String phone, LocalDate birthDate, String password) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.birhDate = birthDate;
		this.password = password;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDate getBirhDate() {
		return birhDate;
	}

	public void setBirhDate(LocalDate birhDate) {
		this.birhDate = birhDate;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", birhDate=" + birhDate
				+ ", password=" + password + "]";
	}
	
	
}