package com.testlab.demo.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
//from user input we create a new employee
public class EmployeeRequestDTO {

	String firstName;
	String lastName;
	@NotBlank
	@Email
	String email;
	
	@JsonProperty("passport")
	private PassportRequestDTO passport;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public PassportRequestDTO getPassportReqDto() {
		return passport;
	}

	public void setPassportReqDto(PassportRequestDTO passportReqDto) {
		this.passport = passportReqDto;
	}
	
	
	
	
}
