package com.jsp.springcore4;

import org.springframework.stereotype.Component;

@Component(value = "Dell")
public class Dell implements Laptop {

	@Override
	public void code() {
		System.out.println("Emp is coding using dell laptop");		
	}

}
