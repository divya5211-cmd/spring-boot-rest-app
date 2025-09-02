package com.example.rest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.rest.entity.Employee;
import com.example.rest.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	@PostMapping("/create")
	public Employee createEmployee(@RequestBody Employee employee) {
		return employeeService.createEmployee(employee);

	}

	@GetMapping("/get/{id}")
	public Optional<Employee> getByid(@PathVariable Long id) {
		return employeeService.getEmployeeByID(id);
	}

	@GetMapping("/list")
	public List<Employee> getByid() {
		return employeeService.getAll();
	}
	
	@PutMapping("/update")
	
	public Optional<Employee> updateEmp(@RequestBody Employee emp) {
		return employeeService.updateEmp(emp);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deletEmp(@PathVariable Long id) {
		employeeService.deletEmp(id);
	}
}
