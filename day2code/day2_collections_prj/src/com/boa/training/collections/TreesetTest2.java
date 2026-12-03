package com.boa.training.collections;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class  Pair implements  Comparable<Pair>{
	private int first;
	private int second;
	public Pair(int first, int second) {
		super();
		this.first = first;
		this.second = second;
	}
	@Override
	public String toString() {
		return "Pair [first=" + first + ", second=" + second + "]";
	}
	@Override
	public int compareTo(Pair p) {
		// TODO Auto-generated method stub
		int comp=0;
		if(first<p.first) {
			comp=-1;
		}
		else if(first>p.first) {
			comp=1;
		}
		return comp;
	}
	public int getFirst() {
		return first;
	}
	public void setFirst(int first) {
		this.first = first;
	}
	public int getSecond() {
		return second;
	}
	public void setSecond(int second) {
		this.second = second;
	}
	
	
}

public class TreesetTest2 {
public static void main(String[] args) {
	Comparator<Pair> pairComparator=new Comparator<Pair>() {
		
		@Override
		public int compare(Pair o1, Pair o2) {
			// TODO Auto-generated method stub
			int comp=0;
			comp= Integer.valueOf(o1.getFirst()+o1.getSecond()).compareTo(Integer.valueOf(o2.getFirst()+
					o2.getSecond()));
			return comp;
		}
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
