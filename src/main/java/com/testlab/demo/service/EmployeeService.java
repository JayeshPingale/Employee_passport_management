package com.testlab.demo.service;

import java.util.List;

import com.testlab.demo.DTO.EmployeeRequestDTO;
import com.testlab.demo.DTO.EmployeeResponseDTO;

public interface EmployeeService {
	EmployeeResponseDTO createEmployee(EmployeeRequestDTO req);
	
	EmployeeResponseDTO getEmployeeByID(Integer id);
	
	List<EmployeeResponseDTO> getAllEmployees();
	
	EmployeeResponseDTO updateEmployee(int id,EmployeeRequestDTO req);
	
	void deleteEmployee(int id);
}
