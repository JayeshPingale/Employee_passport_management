package com.testlab.demo.mapper;

import java.util.List;

import com.testlab.demo.DTO.EmployeeRequestDTO;
import com.testlab.demo.DTO.EmployeeResponseDTO;
import com.testlab.demo.DTO.PassportResponseDTO;
import com.testlab.demo.entity.Employee;
import com.testlab.demo.entity.Passport;

public class EmployeeMapper {

	public EmployeeMapper() {
	}
	
	
	// 1.RequestDTO -> Entity
	public static Employee toEntity(EmployeeRequestDTO req) {
	    if (req == null) return null;

	    Employee emp = new Employee();
	    emp.setFirstName(req.getFirstName());
	    emp.setLastName(req.getLastName());
	    emp.setEmail(req.getEmail());

	    if (req.getPassportReqDto() != null) {
	        Passport pass = new Passport();
	        pass.setPassport_number(req.getPassportReqDto().getPassportNumber());
	        pass.setIssue_date(req.getPassportReqDto().getIssueDate());
	        pass.setExpiry_date(req.getPassportReqDto().getExpiryDate());
	        emp.setPassport(pass);  
	    }

	    return emp;
	}

	//2. Entity -> Response DTO
	public static EmployeeResponseDTO toResponse(Employee e) {

		if (e == null)
			return null;

		EmployeeResponseDTO resp = new EmployeeResponseDTO();

		resp.setId(e.getId());
		resp.setFirstName(e.getFirstName());
		resp.setLastName(e.getLastName());
		resp.setEmail(e.getEmail());

		if (e.getPassport() != null) {
			PassportResponseDTO pass_resp = new PassportResponseDTO();
			pass_resp.setPassportNumber(e.getPassport().getPassport_number());
			pass_resp.setIssueDate(e.getPassport().getIssue_date());
			pass_resp.setExpiryDate(e.getPassport().getExpiry_date());
			resp.setPassportResp(pass_resp);
		}
		return resp;
	}


	

	// Update Entity from DTO (for UPDATE API)
//	public static void updateEntity(Employee emp, EmployeeRequestDTO req) {
//	    if (emp == null || req == null) return;
//
//	    emp.setFirstName(req.getFirstName());
//	    emp.setLastName(req.getLastName());
//	    emp.setEmail(req.getEmail());
//
//	    if (req.getPassportReqDto() != null) {
//	        if (emp.getPassport() == null) {
//	            emp.setPassport(new Passport());
//	        }
//	        emp.getPassport().setPassport_number(req.getPassportReqDto().getPassportNumber());
//	        emp.getPassport().setIssue_date(req.getPassportReqDto().getIssueDate());
//	        emp.getPassport().setExpiry_date(req.getPassportReqDto().getExpiryDate());
//	    }
//	}
	public static void updateEntity(Employee emp, EmployeeRequestDTO req) {
	    if (emp == null || req == null) return;

	    if (req.getFirstName() != null) {
	        emp.setFirstName(req.getFirstName());
	    }
	    if (req.getLastName() != null) {
	        emp.setLastName(req.getLastName());
	    }
	    if (req.getEmail() != null) {
	        emp.setEmail(req.getEmail());
	    }
//
//	    // Passport update
//	    if (req.getPassportReqDto() != null) {
//	        if (emp.getPassport() == null) {
//	            emp.setPassport(new Passport());
//	        }
//	        PassportRequestDTO pReq = req.getPassportReqDto();
//
//	        if (pReq.getPassportNumber() != null) {
//	            emp.getPassport().setPassport_number(pReq.getPassportNumber());
//	        }
//	        if (pReq.getIssueDate() != null) {
//	            emp.getPassport().setIssue_date(pReq.getIssueDate());
//	        }
//	        if (pReq.getExpiryDate() != null) {
//	            emp.getPassport().setExpiry_date(pReq.getExpiryDate());
//	        }
//	    }
	}


//	//Entity list -> ResponseDTO(for getting all API GET request)
//	public static List<EmployeeResponseDTO> toResponseList(List<Employee> employees) {
//	    if (employees == null) return null;
//	    return employees.stream().map(EmployeeMapper::toResponse).toList();
//	}

}
