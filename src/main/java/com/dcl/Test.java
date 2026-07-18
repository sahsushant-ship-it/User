package com.dcl;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		User u=context.getBean(User.class);
		u.RunningId();
		context.close();
		System.out.println("program terminated");
	}

}
