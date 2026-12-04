package com.boa.training.restapp.service;



import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

import com.boa.training.restapp.model.Employee;


@Service

public class EmployeeService {
	private TreeMap<Integer,Employee> map=new TreeMap<>();

	public EmployeeService() {
		super();
		// TODO Auto-generated constructor stub
		map.put(1001, new Employee(1001, "Arvind", "Developer"));
		map.put(1002, new Employee(1002, "Surya", "Accountant"));
		map.put(1003, new Employee(1003, "Deva", "Architect"));
	}
	
	public Employee findEmployee(int id)
	{
		
		return map.get(id);
	}
	
	public List<Employee> getAllEmployees()
	{
		return new ArrayList<>(map.values());
	}
	
	public int addEmployee(Employee e)
	{
		int id=map.lastKey()+1;
		e.setId(id);
		map.put(id, e);
		return id;
	}
	
	public int updateEmployee(int id,Employee e)
	{
		Employee e1=map.get(id);
		e1.setName(e.getName());
		e1.setDesignation(e.getDesignation());
		return id;
	}
	
	public int removeEmployee(int id) {
		map.remove(id);
		return id;
	}
}
