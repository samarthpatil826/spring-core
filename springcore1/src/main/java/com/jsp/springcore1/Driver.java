package com.jsp.springcore1;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Driver {

	public static void main(String[] args) {
		
		Resource rs = new ClassPathResource("spring_config.xml");
		
		XmlBeanFactory xb= new XmlBeanFactory(rs);
		
		xb.getBean(Demo.class);
		
	}
}
