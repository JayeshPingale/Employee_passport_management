package com.testlab.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "passport")
public class Passport {
	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;

	
	@Column(name = "passport_number", nullable = false, unique = true)
	@Pattern(regexp = "^[A-Z]{4}[0-9]{3}$", message = "Passport number must be 4 letters followed by 3 digits (e.g. ABCD123)")
	String passport_number;

	@Column(name = "issue_date", nullable = false)
	@PastOrPresent(message = "Issue date must be today or in the past")
	private LocalDate issue_date;

	@Column(name = "expiry_date",nullable = false)
	private LocalDate expiry_date;

	@OneToOne(mappedBy = "passport")
	private Employee employee;
	
	public Passport() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPassport_number() {
		return passport_number;
	}

	public void setPassport_number(String passport_number) {
		this.passport_number = passport_number;
	}

	public LocalDate getIssue_date() {
		return issue_date;
	}

	public void setIssue_date(LocalDate issue_date) {
		this.issue_date = issue_date;
	}

	public LocalDate getExpiry_date() {
		return expiry_date;
	}

	public void setExpiry_date(LocalDate expiry_date) {
		this.expiry_date = expiry_date;
	}


	
}
