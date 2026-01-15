package com.test;

import org.springframework.stereotype.Component;

@Component("satara")
public class Satara implements Address {
	public void street() {
		System.out.println("powai naka");
	}

}
