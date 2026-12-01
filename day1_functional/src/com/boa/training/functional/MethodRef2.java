package com.boa.training.functional;

interface I5{
	String greet(String s);
}
class  P{
	String message(String name) {
		return "Do well "+name;
	}
}

public class MethodRef2 {
public static void main(String[] args) {
	P p1=new P();
	I5 i=p1::message;
	System.out.println(i.greet("Arjun"));
}
}
