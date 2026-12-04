package com.boa.training.firstspringbootapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {
	
	@GetMapping("/welcome")
	public String message() {
		return "<html><h2>Welcome to Spring Boot----</h2>";
	}

}
