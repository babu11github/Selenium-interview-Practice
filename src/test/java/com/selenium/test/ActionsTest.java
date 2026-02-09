package com.selenium.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class ActionsTest  extends CommonClasss{
	//@Test
	public void popUp() {
		Actions action = new Actions(driver);
		driver.get("https://www.bandhanlife.com/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement planbutton = wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("//li[@class='menu-item menu-item--expanded plans']")));
		action.moveToElement(planbutton).perform();
		
		WebElement ulipplan = wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("//li[@class='menu-item menu-item--expanded menuLinkWithImg ulip']")));
		action.moveToElement(ulipplan).perform();
		
		WebElement Clickulipplus = wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("//a[@href='/online-plans/ulip-plus']")));
		action.moveToElement(Clickulipplus).click().perform();
		
		System.out.println(driver.getCurrentUrl());

	}
	
	//@Test
	public void mouseHoverAndClickTest() throws InterruptedException {
		//1.hover
		//2.left click
		//3.Right click
		//4.Double click
		
		Actions action = new Actions(driver);
		driver.get("https://www.facebook.com/");
		//Mouse hover
		WebElement forgot = driver.findElement(By.linkText("Forgot password?"));
		action.moveToElement(forgot).build().perform();
		action.click().build().perform();
		
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		//Right click
		WebElement right = driver.findElement(By.xpath("//span[text()='right click me']"));
		action.contextClick(right).build().perform();
		Thread.sleep(4000);
		
		//Double click
		WebElement doubleButton = driver.findElement(By.tagName("button"));
		action.doubleClick(doubleButton).build().perform();
		Thread.sleep(4000);	
		
	}
	
	@Test
	public void clickAndHold() throws InterruptedException {
		Actions action = new Actions(driver);
		driver.navigate().to("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		
		driver.findElement(By.cssSelector(".icon-cancel")).click();
		
		driver.findElement(By.id("password")).sendKeys("123456");
		
		WebElement eye = driver.findElement(By.cssSelector("button img"));
		
		action.clickAndHold(eye).build().perform();
		Thread.sleep(2000);
	
		action.release().build().perform();
		Thread.sleep(2000);
		
	}

}
