package com.example.demo.beans.contructorinj.withoutannotation;

import org.springframework.stereotype.Component;

@Component
public class Prepaid implements Plan{

	@Override
	public Boolean enrolltoPlan() {
		return true;
	}

}
