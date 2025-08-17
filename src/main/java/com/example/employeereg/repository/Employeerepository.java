package com.example.employeereg.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeereg.model.Employee;

public interface Employeerepository extends JpaRepository<Employee, Long>{

	
}
