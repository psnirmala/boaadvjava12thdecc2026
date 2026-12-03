package com.boa.training.collections;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;



public class TreesetTest3 {
public static void main(String[] args) {
	Comparator<Pair> pairComparator=(o1,o2)->{
			int comp=0;
			comp= Integer.valueOf(o1.getFirst()+o1.getSecond()).compareTo(Integer.valueOf(o2.getFirst()+
					o2.getSecond()));
			return comp;
		};
	
	Set<Pair> set=new TreeSet<>(pairComparator);
	set.add(new Pair(23,11));
	set.add(new Pair(22,5));
	set.add(new Pair(12,5));
	set.add(new Pair(12,22));
	set.add(new Pair(23,13));
	System.out.println(set);
}
}
