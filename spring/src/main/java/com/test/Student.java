package com.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	Address address;
	
	@Qualifier("satara")
	@Autowired
	void setAddress(Address address) {
		this.address = address;
	}
	
	Address getAddress() {
		return address;
	}
	
	public Student() {
		super();
	}
	
	
	void gun() {
		System.out.println("in student gun");
	}

}
