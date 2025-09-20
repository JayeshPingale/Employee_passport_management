package com.testlab.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.testlab.demo.DTO.EmployeeRequestDTO;
import com.testlab.demo.DTO.EmployeeResponseDTO;
import com.testlab.demo.Exception.NotFoundException;
import com.testlab.demo.entity.Employee;
import com.testlab.demo.mapper.EmployeeMapper;
import com.testlab.demo.repository.EmployeeRepository;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository emp_repo;
	@Autowired
	public EmployeeServiceImpl(EmployeeRepository emp_repo) {
		this.emp_repo = emp_repo;
	}


	@Override
	public EmployeeResponseDTO createEmployee(EmployeeRequestDTO req) {
		//checks for email
	    if (emp_repo.existsByEmail(req.getEmail())) {
	        throw new IllegalArgumentException("Email already exists: " + req.getEmail());
	    }
	    Employee emp = EmployeeMapper.toEntity(req);
	    //validates
	    if (emp.getPassport() != null) {
	        if (!emp.getPassport().getExpiry_date().equals(emp.getPassport().getIssue_date().plusYears(10))) {
	            throw new IllegalArgumentException("Expiry date must be exactly 10 years after issue date");
	        }
	    }  
	    emp = emp_repo.save(emp);
	    return EmployeeMapper.toResponse(emp);
	}
	@Override
	@Transactional(readOnly = true)
	public EmployeeResponseDTO getEmployeeByID(Integer id) {
		Employee emp = emp_repo.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
		return EmployeeMapper.toResponse(emp);
	}

	@Override
	@Transactional(readOnly = true)
	public List<EmployeeResponseDTO> getAllEmployees() {

		return emp_repo.findAll().stream().map(EmployeeMapper::toResponse).toList();
	}

//	@Override
//	public EmployeeResponseDTO updateEmployee(int id, EmployeeRequestDTO req) {
//		Employee emp = emp_repo.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
//		EmployeeMapper.updateEntity(emp, req);
//		return EmployeeMapper.toResponse(emp_repo.save(emp));
//	}

	@Override
	public EmployeeResponseDTO updateEmployee(int id, EmployeeRequestDTO req) {
	    Employee emp = emp_repo.findById(id)
	        .orElseThrow(() -> new NotFoundException("Employee not found: " + id));

	    // only email can be updated
	    if (req.getFirstName() != null || req.getLastName() != null || req.getPassportReqDto() != null) {
	        throw new IllegalArgumentException("Only email can be updated");
	    }

	    // Only email update
	    if (req.getEmail() != null) {
	        emp.setEmail(req.getEmail());
	    }

	    return EmployeeMapper.toResponse(emp_repo.save(emp));
	}
	@Override
	public void deleteEmployee(int id) {
		if (!emp_repo.existsById(id)) {
			throw new NotFoundException("id doesnt exists" + id);
		}

		emp_repo.deleteById(id);

	}

}
