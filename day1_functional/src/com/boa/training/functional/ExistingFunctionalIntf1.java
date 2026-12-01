package com.boa.training.functional;

public class ExistingFunctionalIntf1 {
	public static void main(String[] args) {
		Runnable r1=()->{
			for(int i=1;i<=50;i++) {
				System.out.println("thread-1 "+i);
			}
		};

		Runnable r2=()->{
			for(int i=1;i<=50;i++) {
				System.out.println("thread-2 "+i);
			}
		};

		Thread first=new Thread(r1);
		first.start();
		
		Thread second=new Thread(r2);
		second.start();
		
	
	}

}
