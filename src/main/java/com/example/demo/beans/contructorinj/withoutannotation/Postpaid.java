package com.example.demo.beans.contructorinj.withoutannotation;

import org.springframework.stereotype.Component;

@Component
public class Postpaid implements Plan {

	@Override
	public Boolean enrolltoPlan() {
		return true;
	}

}
