package com.boa.training.functional;
interface I4{
	String greet(String name);
	
	
}

class X{
	static String sayGoodMorning(String n) {
		return "Good Morning "+n;
	}
}
public class MethodRefTest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I4 i=X::sayGoodMorning;
		String msg=i.greet("Arjun");
		System.out.println(msg);
		printMsg(X::sayGoodMorning,"Deva");
		printMsg(a->"Good  Afternoon "+a,"Akash");

	}
	
	static void printMsg(I4 i4,String name) {
		System.out.println(i4.greet(name));
	}

}
