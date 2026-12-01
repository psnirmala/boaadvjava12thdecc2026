package com.boa.training.functional;


interface K{
	String transform(String s);
}
public class MethodRefTest5 {
public static void main(String[] args) {
	
	K k=s->s.toUpperCase();
	System.out.println(k.transform("hello"));
	k=String::toUpperCase;
	System.out.println(k.transform("hello"));
	k=String::toLowerCase;
	System.out.println(k.transform("Hello World"));
	
}
}
