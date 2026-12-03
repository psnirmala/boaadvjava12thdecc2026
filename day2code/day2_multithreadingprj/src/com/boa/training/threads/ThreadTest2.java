package com.boa.training.threads;

class FirstThread extends Thread{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1;i<=50;i++) {
			System.out.println("Inside first thread "+i);
		}
	}
	
}

class SecondThread extends Thread{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1;i<=50;i++) {
			System.out.println("Inside second thread "+i);
		}
	}
	
}

public class ThreadTest2 {
public static void main(String[] args) {
	FirstThread t1=new FirstThread();
	SecondThread t2=new SecondThread();
	
	t1.start();
	t2.start();
}
}
