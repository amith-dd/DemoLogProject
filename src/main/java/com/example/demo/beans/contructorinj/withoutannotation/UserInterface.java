package com.example.demo.beans.contructorinj.withoutannotation;

public class UserInterface {
	public static void main(String[] args) {
	
		Customer customer = new Customer();
		//customer.setPlan(plan);
		customer.register();
	}
}
