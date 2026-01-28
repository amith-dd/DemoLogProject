package com.example.demo.beans.contructorinj.withannotation;

import org.springframework.stereotype.Component;

@Component
public class Demo {

	public Demo() {
		System.out.println("from demo cons");
	}
	


}
