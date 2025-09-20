package com.testlab.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testlab.demo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	boolean existsByEmail(String email);

}
