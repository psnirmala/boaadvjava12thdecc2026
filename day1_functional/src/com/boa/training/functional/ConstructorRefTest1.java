package com.boa.training.functional;
class Customer{
	private int id;
	private String name;
	Customer(){
		id=0;
		name="unknown";
	}
	Customer(int id){
		this.id=id;
		name="Unknown";
	}
    Customer(int id, String name) {
	
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}
	
	
}

interface CustomerFactory1{
	Customer createCustomer();
}

interface CustomerFactory2{
	Customer createCustomer(int id);
}
interface CustomerFactory3{
	Customer createCustomer(int id,String name);
}


public class ConstructorRefTest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CustomerFactory1 factory1=Customer::new;
		CustomerFactory2 factory2=Customer::new;
		CustomerFactory3 factory3=Customer::new;
		
		Customer customer1=factory1.createCustomer();
		Customer customer2=factory2.createCustomer(45221);
		Customer customer3=factory3.createCustomer(23232,"Akash");
		
		System.out.println(customer1);
		System.out.println(customer2);
		System.out.println(customer3);
		
	}

}
