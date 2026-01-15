package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

	public static void main(String[] args) {
		ApplicationContext app = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Student s = app.getBean(Student.class);
		Address add = s.getAddress();
		add.street();
		s.gun();
		System.out.println("context created");
	}

}
