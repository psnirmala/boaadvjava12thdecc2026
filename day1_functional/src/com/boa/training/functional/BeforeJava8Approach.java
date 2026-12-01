package com.boa.training.functional;

interface I1{
	void test();
}

class C implements I1{

	@Override
	public void test() {
		// TODO Auto-generated method stub
		System.out.println("method test");
	}
	
}

public class BeforeJava8Approach {
public static void main(String[] args) {
	I1 i1=new C();
	i1.test();
}
}
