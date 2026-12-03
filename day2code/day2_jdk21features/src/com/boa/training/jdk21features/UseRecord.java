package com.boa.training.jdk21features;

public class UseRecord {
public static void main(String[] args) {
	Employee employee=new Employee(12133, "Rajiv",
			"Developer");
	System.out.println(employee.id()+"\t"+
			employee.name()+"\t"+employee.designation());
	System.out.println(employee);
}
}
