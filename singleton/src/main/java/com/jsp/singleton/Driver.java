package com.jsp.singleton;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ApplicationContext ac= new AnnotationConfigApplicationContext(Config.class);
		
		Employee e1 = ac.getBean(Employee.class);
		
		Employee e2 = ac.getBean(Employee.class);
		
		System.out.println(e1);
		System.out.println(e2);
	}

}
