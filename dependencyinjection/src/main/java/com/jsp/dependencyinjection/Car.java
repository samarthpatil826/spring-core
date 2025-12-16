package com.jsp.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	private Engine engine;
	
	@Autowired
	public Car(Engine engine) {
		
		this.engine=engine;
	}
	
	public void move() {
		
		engine.start();
		System.out.println("Car Moving");
		System.out.println("Engine : "+engine);
	}

}
