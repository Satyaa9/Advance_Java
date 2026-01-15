package com.test;

import org.springframework.stereotype.Component;

@Component("pune")
public class Pune implements Address{
	public void street() {
		System.out.println("Budhavar peth");
	}
}
