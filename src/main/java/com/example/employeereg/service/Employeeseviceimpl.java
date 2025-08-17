package com.example.employeereg.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeereg.dto.EmployeeDTO;
import com.example.employeereg.exception.EmployeeNotFoundException;
import com.example.employeereg.model.Employee;
import com.example.employeereg.repository.Employeerepository;

@Service
public class Employeeseviceimpl implements Employeeservice{

	
	@Autowired
	Employeerepository employeerepository;
	
	@Override
	public List<EmployeeDTO> getAll() {
	    return employeerepository.findAll()
	            .stream()
	            .map(emp -> new EmployeeDTO(
	                    emp.getId(),
	                    emp.getName(),
	                    emp.getEmail(),
	                    emp.getDepartment(),
	                    emp.getSalary()
	            ))
	            .collect(Collectors.toList());
	}


	@Override
	public EmployeeDTO getbyid(long id) {

		Employee emp = employeerepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException ("Employee not found with ID: " + id));

			return new EmployeeDTO(emp.getId(),emp.getName(),emp.getEmail(),emp.getDepartment(),emp.getSalary());

	}

	@Override
	public EmployeeDTO postemployee(EmployeeDTO dto) {
		
		Employee employee=new Employee();
		employee.setDepartment(dto.getDepartment());
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setSalary(dto.getSalary());
		
		Employee updatedEmployee=employeerepository.save(employee);
		
		return new EmployeeDTO(
	            updatedEmployee.getId(),
	            updatedEmployee.getName(),
	            updatedEmployee.getEmail(),
	            updatedEmployee.getDepartment(),
	            updatedEmployee.getSalary()
	    ); 
	}

	@Override
	public EmployeeDTO update(long id,EmployeeDTO dto) {
		
		Employee existingEmployee = employeerepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));
		
		 	existingEmployee.setName(dto.getName());
		    existingEmployee.setEmail(dto.getEmail());
		    existingEmployee.setDepartment(dto.getDepartment());
		    existingEmployee.setSalary(dto.getSalary());

		    Employee updatedEmployee = employeerepository.save(existingEmployee);

		    return new EmployeeDTO(
		            updatedEmployee.getId(),
		            updatedEmployee.getName(),
		            updatedEmployee.getEmail(),
		            updatedEmployee.getDepartment(),
		            updatedEmployee.getSalary()
		    );

	}

	@Override
	public String delete(long id) {

		Employee existingEmployee = employeerepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException ("Employee not found with ID: " + id));


	    employeerepository.delete(existingEmployee);
	    
	    return existingEmployee.getName()+" deleted from DB";
	}

}
