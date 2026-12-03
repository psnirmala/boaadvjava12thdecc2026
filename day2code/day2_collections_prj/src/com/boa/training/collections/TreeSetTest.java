package com.boa.training.collections;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetTest {

	public static void main(String[] args) {
		
			Set<String> set=new TreeSet<>();
			
			set.add("orange");
			set.add("banana");
			set.add("banana");
			set.add("grape");
			set.add("mango");
			set.add("apple");
			System.out.println("using enhanced for loop");
			for(String s:set) {
				System.out.println(s);
			}
			

	}

}
