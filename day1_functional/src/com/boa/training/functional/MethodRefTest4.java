package com.boa.training.functional;

class D{
	void test(int a,String b,double c) {
		System.out.println("processing "+a+" , "+b+" and "+c);
	}
}

interface J{
	void method1(D d,int x,String y,double z);
}
public class MethodRefTest4 {
public static void main(String[] args) {
	J j=(a,b,c,d)->a.test(b, c, d);
	D d=new D();
	j.method1(d, 4, "sample string", 20.45);
	
	j=D::test;
	j.method1(d, 5, "another string", 34.45);
}
}
