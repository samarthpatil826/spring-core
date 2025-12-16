package com.jsp.setterdependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	
	public static void main(String[] args) {
		
		ApplicationContext ac= new AnnotationConfigApplicationContext(Config.class);
		
		Mobile mb = ac.getBean(Mobile.class);
		System.out.println(mb.getSim());
	}
}
