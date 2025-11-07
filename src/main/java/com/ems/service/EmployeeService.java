package com.ems.service;

import org.springframework.stereotype.Service;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		super();
		this.repository = repository;
	}

	public Employee saveEmployee(Employee employee) {
		
		return repository.save(employee);
	}
	
}
