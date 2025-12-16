package com.jsp.springcore3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

	@Autowired
    private Engine engine;
	
	public Car() {
		
		System.out.println("Car Class......");
		System.out.println("Engine is : "+engine);
	}
	
	public void drive() {
		
		System.out.println("Driving Car");
	}
}
