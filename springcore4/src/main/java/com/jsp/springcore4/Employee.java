package com.jsp.springcore4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	@Autowired
	@Qualifier(value = "Dell")
	private Laptop laptop;
	
	public Employee() {
		
		System.out.println("Emp Class");
	}
	
	public void work() {
		
		laptop.code();
//		laptop.code();
		System.out.println("Emp is Working");
	}

}
