package com.jsp.springcore3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	
	public static void main(String[] args) {
		
		
		ApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		Engine eg = ac.getBean(Engine.class);
		eg.start();
		System.out.println("Engine is : "+eg);

		
	}

}
