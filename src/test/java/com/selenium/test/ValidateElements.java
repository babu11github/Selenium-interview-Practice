package com.selenium.test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class ValidateElements extends CommonClasss{
	
	@Test
	public void validate() {
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		System.out.println("Browser launched and application opened successfully");
		
		WebElement myText = driver.findElement(By.name("my-text"));
		Assert.assertTrue(myText.isDisplayed());
		System.out.println("Text input field is displyed");
		
		WebElement buttonElement = driver.findElement(By.tagName("button"));
		Assert.assertTrue(buttonElement.isEnabled());
		System.out.println("submit button is enabled");
		
		WebElement myRadio = driver.findElement(By.id("my-radio-2"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", myRadio);
		myRadio.click();
		Assert.assertTrue(myRadio.isSelected());
		System.out.println("radio button is selected sucessfully");
		
	}

}
