package com.selenium.test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class OpenConsoleJS extends CommonClasss{
	@Test
	public void bandhanbankTest() {
		driver.get("https://opsconsole.qa-bandhanlife.com/");
		WebElement username = driver.findElement(By.xpath("(//input[@id='signInFormUsername'])[2]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", username);
		username.sendKeys("BabuN");
		
		WebElement password = driver.findElement(By.xpath("(//input[@id='signInFormPassword'])[2]"));
		JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].click()", password);
		password.sendKeys("Test123");
	
	}

}
