package com.boa.training.functional;

interface I{
	void m1();
	default void m2() {
		System.out.println("method m2");
	}
	
	void m3();
}

class A implements I{

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("method m1");
	}

	@Override
	public void m3() {
		// TODO Auto-generated method stub
		System.out.println("method m3");
		
	}
	
}

public class InterfaceTest1 {
	public static void main(String[] args) {
		A a1=new A();
		a1.m1();
		a1.m2();
		a1.m3();
	}

}
