package com.testlab.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testlab.demo.DTO.EmployeeRequestDTO;
import com.testlab.demo.DTO.EmployeeResponseDTO;
import com.testlab.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	private EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	// create new Employee
	@RequestMapping
	public ResponseEntity<EmployeeResponseDTO> create(@Valid @RequestBody EmployeeRequestDTO req) {
		EmployeeResponseDTO resp = service.createEmployee(req);
		return ResponseEntity.created(URI.create("/api/employees/" + resp.getId())).body(resp);

	}

	// find employee by id
	@GetMapping("{id}")
	public ResponseEntity<EmployeeResponseDTO> get(@PathVariable int id) {
		return ResponseEntity.ok(service.getEmployeeByID(id));
	}

	// get all employees
	@GetMapping
	public ResponseEntity<List<EmployeeResponseDTO>> list() {
		return ResponseEntity.ok(service.getAllEmployees());
	}

	// update employee 
	@RequestMapping("{id}")
	public ResponseEntity<EmployeeResponseDTO> update(@PathVariable int id,
			@Valid @RequestBody EmployeeRequestDTO request) {
		return ResponseEntity.ok(service.updateEmployee(id, request));
	}

	
	//delete an employee
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable int id) {
		service.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}
}
