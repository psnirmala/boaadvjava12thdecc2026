package com.boa.training.collections;

public class Customer {
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		System.out.println("hashcode  of "+id);
		return id ^  name.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		
		boolean eq=false;
		Customer c=(Customer)obj;
		System.out.println("equals ---comparing "+id+" with "+c.id);
		if(id==c.id && name.equals(c.name)) {
			eq=true;
		}
		return eq;
	}
	
	

}
