package com.boa.training.restjpaapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boa.training.restjpaapp.model.Employee;
import com.boa.training.restjpaapp.service.EmployeeService;

@RestController
@RequestMapping("/emp") //can be accessed through url http://localhost:8080/emp
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	//http://localhost:8080/emp/1001---1001 will be assigned to {id}
	@GetMapping(path="/{id}",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.TEXT_PLAIN_VALUE})
	public ResponseEntity<?> getEmployeeDetail(@PathVariable("id")int empId) 
	{
		Employee employee=service.findEmployee(empId);
		if(employee==null) {
			return new ResponseEntity<String>("No such employee with ID "+empId,
					HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	//url for this will be http://localhost:8080/emp
	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Employee>> getAllEmployees()
	{
		List<Employee> employees=service.getAllEmployees();
		return new ResponseEntity<>(employees,HttpStatus.OK);
	}
	
	@PostMapping(produces = MediaType.TEXT_PLAIN_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE
			)
	public ResponseEntity<String> addEmployee( @RequestBody Employee e)
	{
		System.out.println(e);
		int id=service.addEmployee(e);
		return new ResponseEntity<String>("Employee with id "+id+" added successfully",
				HttpStatus.CREATED);
	}
	@PutMapping(path="/{id}",produces = MediaType.TEXT_PLAIN_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> updateEmployee(@PathVariable("id")int id,@RequestBody Employee e)
	{
		Employee emp=service.findEmployee(id);
		if(emp==null) {
			return new ResponseEntity<String>("No such employee with ID "+id,
					HttpStatus.BAD_REQUEST);
		}
		int empId=service.updateEmployee(id, e);
		return new ResponseEntity<String>("Employee with id "+empId+" updated successfully",
				HttpStatus.OK);
	}
	@DeleteMapping(path="/{id}",produces = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<String> removeEmployee(@PathVariable("id")int empId)
	{
		Employee emp=service.findEmployee(empId);
		if(emp==null) {
			return new ResponseEntity<String>("No such employee with ID "+empId,
					HttpStatus.BAD_REQUEST);
		}
		int id=service.removeEmployee(empId);
		return new ResponseEntity<String>("Employee with id "+id+" removed successfully",
				HttpStatus.OK);
	}
}
