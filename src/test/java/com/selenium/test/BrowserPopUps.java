package com.selenium.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class BrowserPopUps extends CommonClasss {
	
	@Test
	public void popUp() {
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.name("proceed")).click();
		
		Alert al = driver.switchTo().alert();
	
		String text = al.getText();
		System.out.println(text);
		
		if(text.equals("Please enter a valid user name")) {
			System.out.println("alert text is correct");
		}
		else {
			System.out.println("Alert text is not correct");
		}
		
		al.accept();
		//al.dismiss();
	}

}
