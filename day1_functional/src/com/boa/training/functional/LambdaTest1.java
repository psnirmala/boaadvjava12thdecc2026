package com.boa.training.functional;

@FunctionalInterface
interface I3{
	String greet(String name);
	
}

public class LambdaTest1 {
public static void main(String[] args) {
	I3 i3=n->{
		System.out.println("implementing greet ");
		return "Welcome "+n;
	};
	System.out.println(i3.greet("Arvind"));
}
}
