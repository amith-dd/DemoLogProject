package com.example.demo.beans.contructorinj.withannotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Customer {
	
	
	private Plan plan;

//	 FOR CONSTRUCTOR INJECTION
	@Autowired
	
	public Customer(@Qualifier(value = "prepaid")  Plan plan) {
		System.out.println("from customer cons");
		this.plan = plan;
	}
	
	// for setter injection
	
	public void setPlan(Plan plan) {
	this.plan=plan;
	}
	
	public void register() {
		String out = null;
		out = plan.enrolltoPlan()?"Customer enrolled to a plan":"Customer not enrolled to plan";
		System.out.println(out);
		
	}
	
}
