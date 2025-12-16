package com.jsp.springcore4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ac= new AnnotationConfigApplicationContext(Config.class);
		
		Employee e = ac.getBean(Employee.class);
		
		e.work();
		
	}

}
