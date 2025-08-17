package com.example.employeereg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeereg.dto.EmployeeDTO;
import com.example.employeereg.service.Employeeservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api")
public class Employeecontroller {
	
	@Autowired
	Employeeservice employeeservice;
	
	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeDTO>> getall(){
		return ResponseEntity.ok(employeeservice.getAll());
	}
	
	@GetMapping("/employees/{id}")
	public ResponseEntity<EmployeeDTO> getbyid(@PathVariable Long id){
		
		return ResponseEntity.ok(employeeservice.getbyid(id));
	}
	
	@PostMapping("/employees")
	public ResponseEntity<EmployeeDTO> postemployee(@Valid @RequestBody EmployeeDTO dto){
		
		return ResponseEntity.ok(employeeservice.postemployee(dto));
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<?> update(@PathVariable int id,@Valid @RequestBody EmployeeDTO dto){
		
		return ResponseEntity.ok(employeeservice.update(id, dto));
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<String> deleteemployee(@PathVariable long id){
		
		return ResponseEntity.ok(employeeservice.delete(id));
	}

}
