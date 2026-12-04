package com.boa.training.restjpaapp.service;



import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boa.training.restjpaapp.model.Employee;
import com.boa.training.restjpaapp.repository.EmployeeRepository;


@Service

public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
	
	
	
	
	
	public Employee findEmployee(int id)
	{
		Employee e=null;
		try {
		 e= repository.findById(id).get();
		}catch(Exception e1) {
			return null;
		}
		return e;
	}
	
	public List<Employee> getAllEmployees()
	{
		return repository.findAll();
	}
	
	public int addEmployee(Employee e)
	{
		Employee e1=repository.saveAndFlush(e);
		return e1.getId();
	}
	
	public int updateEmployee(int id,Employee e)
	{
		Employee e1=repository.findById(id).get();
		e1.setName(e.getName());
		e1.setDesignation(e.getDesignation());
		repository.save(e1);
		return id;
	}
	
	public int removeEmployee(int id) {
		Employee e1=repository.findById(id).get();
		repository.delete(e1);
		return id;
	}
}
