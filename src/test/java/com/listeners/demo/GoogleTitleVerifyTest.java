package com.listeners.demo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

@Listeners(com.listeners.demo.ListenerDemoExample.class)
public class GoogleTitleVerifyTest extends CommonClasss{
	
	@Test
	public void googleTest() {
		driver.get("http://www.google.com");
		System.out.println(driver.getTitle());
		
	}
	
	@Test
	public void titleMatch() {
		driver.get("http://www.google.com");
		System.out.println("Testcase2");
	    Assert.assertTrue(false);
		
	}

}
