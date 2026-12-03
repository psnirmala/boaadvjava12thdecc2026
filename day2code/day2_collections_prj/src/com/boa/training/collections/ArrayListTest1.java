package com.boa.training.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListTest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list=new ArrayList<>();
		list.add("apple");
		list.add("orange");
		list.add("banana");
		list.add("banana");
		System.out.println("using enhanced for loop");
		for(String s:list) {
			System.out.println(s);
		}
		
		System.out.println("using iterator");
		Iterator<String> it=list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("using foreach-----modern way");
		list.forEach(elt->System.out.println(elt));
		

	}

}
