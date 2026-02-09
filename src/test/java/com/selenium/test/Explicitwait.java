package com.selenium.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class Explicitwait extends CommonClasss {

	@Test
	public void explicitWait() { 
		
		driver.get("https://www.facebook.com/");
		
		clickOn(driver, driver.findElement(By.xpath("//input[@type='submit']")), 20);
		

     }

	private void clickOn(WebDriver driver, WebElement element, int i) {
		// TODO Auto-generated method stub
		
	}

	public static void clickOn(WebDriver driver,WebElement locator,Duration i) {
		
		new WebDriverWait(driver, i).ignoring(StaleElementReferenceException.class)
		.until(ExpectedConditions.elementToBeClickable(locator));
        locator.click();
	
	}
}