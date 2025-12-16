package com.jsp.springcore4;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value = "Lenovo")
@Primary
public class Lenovo implements Laptop {

	@Override
	public void code() {
		System.out.println("Emp is coding using lenovo");
		
	}

}
