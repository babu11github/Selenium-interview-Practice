package com.sel.synchronization;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class WaitsDemoTest extends CommonClasss {
	
	//@Test
	public void implicitWaitExample() {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		
		driver.findElement(By.cssSelector("#start > button")).click();
		//Implicit wait will keep checking until element is found or timeout happens
		
		WebElement hellotext =  driver.findElement(By.id("finish"));
		System.out.println("implicit wait result :"+hellotext.getText());
		
		
	}
	
	//@Test
	public void explicitWaitExample() throws InterruptedException {
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		
		driver.findElement(By.cssSelector("#start > button")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		Boolean hellotext = wait.until(
				ExpectedConditions.invisibilityOfElementLocated(By.id("finish"))
	    );
		Thread.sleep(3000);
		System.out.println("implicit wait result :"+hellotext);
	}
	
	@Test
	public void fluentWaitExample() throws InterruptedException {
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		
		WebElement enable = driver.findElement(By.xpath("//button[text()='Enable']"));
		enable.click();
		
		WebElement textBox = driver.findElement(By.cssSelector("input[type='text']"));
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(15));
		wait.pollingEvery(Duration.ofMillis(3000));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(ElementNotInteractableException.class);
		wait.until(ExpectedConditions.elementToBeClickable(textBox));
		textBox.sendKeys("Varshil");
	}

}
