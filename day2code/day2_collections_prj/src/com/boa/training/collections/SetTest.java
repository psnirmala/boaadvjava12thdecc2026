package com.boa.training.collections;


import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> set=new HashSet<String>();
		set.add("apple");
		set.add("orange");
		set.add("banana");
		set.add("banana");
		System.out.println("using enhanced for loop");
		for(String s:set) {
			System.out.println(s);
		}
		
		System.out.println("using iterator");
		Iterator<String> it=set.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("using foreach-----modern way");
		set.forEach(elt->System.out.println(elt));
		

	}

}
