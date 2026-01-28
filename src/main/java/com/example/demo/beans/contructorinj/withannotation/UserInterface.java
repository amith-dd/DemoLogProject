package com.example.demo.beans.contructorinj.withannotation;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class UserInterface {
	public static void main(String[] args) {
	
		BeanFactory context = new AnnotationConfigApplicationContext(Config.class);
//		Customer customer = context.getBean(Customer.class);
//		customer.register();
	}
}
