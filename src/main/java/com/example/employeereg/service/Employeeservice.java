package com.example.employeereg.service;

import java.util.List;
import java.util.Optional;

import com.example.employeereg.dto.EmployeeDTO;

public interface Employeeservice {

	public List<EmployeeDTO> getAll();
	
	public EmployeeDTO getbyid(long id);
	
	public EmployeeDTO postemployee(EmployeeDTO dto);
	
	public EmployeeDTO update(long id,EmployeeDTO dto);
	
	public String delete(long id);

}
