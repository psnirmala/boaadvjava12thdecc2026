package com.boa.training.functional;

interface B{
	String getData(String s1,String s2);
}

public class MethodRefTest3 {
public static void main(String[] args) {
	B b=(x,y)->x.concat(y);
	String c=b.getData("New ", "Delhi");
	System.out.println(c);
	b=String::concat;
	c=b.getData("Greater ", "Noida");
	System.out.println(c);
	
	
}
}
