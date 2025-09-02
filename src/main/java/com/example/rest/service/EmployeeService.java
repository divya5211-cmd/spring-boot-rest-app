package com.example.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rest.entity.Employee;
import com.example.rest.repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepo employeeRepo;
	
	public Employee createEmployee(Employee emp) {
		return employeeRepo.save(emp);
		
	}
	
	public Optional<Employee> getEmployeeByID(Long id) {
		return employeeRepo.findById(id);
	}
	
	public List<Employee> getAll() {
		return employeeRepo.findAll();
	}
	
	public Optional<Employee> updateEmp(Employee emp) {
		 employeeRepo.save(emp);
		return getEmployeeByID(emp.getId());
		
		
	}
	
	public void deletEmp(Long id) {
		
		employeeRepo.deleteById(id);
	}
}
 