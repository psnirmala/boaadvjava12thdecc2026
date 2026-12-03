package com.boa.training.collections;

import java.util.HashSet;
import java.util.Set;

public class SetTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Customer> set=new HashSet<>();
		set.add(new Customer(1001, "Arjun"));
		set.add(new Customer(1001, "Arjun"));
		set.add(new Customer(1002, "Ramesh"));
		set.add(new Customer(1003, "Surya"));
		set.add(new Customer(1003, "Surya"));
		set.forEach(c->System.out.println(c));

	}

}
