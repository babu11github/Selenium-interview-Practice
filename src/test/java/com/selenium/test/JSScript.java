package com.selenium.test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class JSScript extends CommonClasss {
	
	@Test
	public void JavaScriptExeTest() {
		
		driver.get("https://www.amazon.in/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		
		WebElement footer = driver.findElement(By.xpath("//div[@id='navFooter']"));
		js.executeScript("arguments[0].style.border='3px solid red'",footer);
		
		WebElement yourAccount = driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[7]/ul/li[1]/a"));
		js.executeScript("arguments[0].click()", yourAccount);
		
		System.out.println(driver.getCurrentUrl());
		
		WebElement homePage = driver.findElement(By.id("nav-logo-sprites"));
		js.executeScript("arguments[0].click()", homePage);
	
	}

}
