package com.selenium.test;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class MouseOver extends CommonClasss {

	@Test
	public void frames() throws Exception { 
		
		driver.get("https://www.spicejet.com/");
		
		Actions ac= new Actions(driver);
		
		ac.moveToElement(driver.findElement(By.id("highlight-addons"))).build().perform();
		
		Thread.sleep(4000);
		
		driver.findElement(By.linkText("SpiceLounge")).click();
	}
}
