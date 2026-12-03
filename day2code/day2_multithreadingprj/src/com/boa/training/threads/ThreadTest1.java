package com.boa.training.threads;

class First implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1;i<=50;i++) {
			System.out.println("Inside first thread "+i);
		}
	}
	
}

class Second implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1;i<=50;i++) {
			System.out.println("Inside second thread "+i);
		}
	}
	
}

public class ThreadTest1 {
public static void main(String[] args) {
	First first=new First();
	Second second=new Second();
	
	Thread t1=new Thread(first);
	Thread t2=new Thread(second);
	
	t1.start();
	t2.start();
}
}
