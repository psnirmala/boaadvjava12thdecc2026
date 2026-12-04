package com.boa.training.restjpaapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boa.training.restjpaapp.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
