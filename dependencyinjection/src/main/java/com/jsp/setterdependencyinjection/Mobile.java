package com.jsp.setterdependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Mobile {

	private Sim sim;
	
	public Mobile() {
		
		System.out.println("Mobile Class");
	}

	public Sim getSim() {
		return sim;
	}

	@Autowired
	public void setSim(Sim sim) {
		this.sim = sim;
	}
	
	
}
