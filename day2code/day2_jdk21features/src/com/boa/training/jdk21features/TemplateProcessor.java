package com.boa.training.jdk21features;

public class TemplateProcessor {
public static void main(String[] args) {
	String name="Arjun";
	int age=25;
	
	String result=String.format("Name: %s, Age: %d",name,age);
	System.out.println(result);
}
}
