package com.selenium.test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class WindowBasedPopUp extends CommonClasss {
	
	@Test
	public void WindowpopUp() throws Exception { //when type = file
		
		driver.get("https://html.com/input-type-file/");
	
		driver.findElement(By.id("fileupload")).sendKeys("C:\\Users\\X015184\\Documents\\NonVendorDoc");
		
		Thread.sleep(5000);
	}
	
}
