package com.selenium.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class AgentPortal extends CommonClasss {
	@Test
	public void agentPortalLogin() throws InterruptedException {
		driver.get("https://cxpagentportal.dev.cxp.int.westgroup.com/");

		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("NC00600104@techmahindra.com");

		WebElement action = driver.findElement(By.name("action"));
		action.click();

		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("Babu@232");

		WebElement action1 = driver.findElement(By.name("action"));
		action1.click();

		Thread.sleep(2000);

		//String currentUrl = driver.getCurrentUrl();
		//System.out.println("current url  :"+currentUrl);

		//String pageSource = driver.getPageSource();
		//System.out.println("pageSource :"+ pageSource);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement shadowHost = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".PersonaSelectionPage-button")));

		SearchContext shadowRoot = shadowHost.getShadowRoot();
		WebElement controlBtn = shadowRoot.findElement(By.cssSelector(".control"));

		// Use JS to click the actual element
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", controlBtn);
		Thread.sleep(8000);
		
		
		//This Element is inside single shadow DOM
		WebElement shadowHost1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("saf-logo[appearance='1-color-reversed']")));
		SearchContext cxpTitle = shadowHost1.getShadowRoot();
		Thread.sleep(1000);
		String getCXPTitle = cxpTitle.findElement(By.cssSelector(".product-name")).getText();
		System.out.println("CXP Agent Portal Title :" + getCXPTitle);
		
		
		WebElement shadowHost2 = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#preferencesBtn")));
		SearchContext preferencesBtn = shadowHost2.getShadowRoot();
		Thread.sleep(1000);
		WebElement prefBtn = preferencesBtn.findElement(By.cssSelector(".control"));
		Thread.sleep(1000);
	
		        // Use JS to click the actual element
				JavascriptExecutor js1 = (JavascriptExecutor) driver;
				js1.executeScript("arguments[0].click();", prefBtn);
				Thread.sleep(4000);
		
		//This Element is inside single shadow DOM
		Thread.sleep(1000);
		SearchContext receiveEmail = driver.findElement(By.cssSelector("#orderAssignedSwitch")).getShadowRoot();
		Thread.sleep(1000);
		receiveEmail.findElement(By.cssSelector(".switch")).click();
		
		//This Element is inside single shadow DOM
		Thread.sleep(1000);
		SearchContext orderCancelled = driver.findElement(By.cssSelector("#orderCancelledSwitch")).getShadowRoot();
		Thread.sleep(1000);
		orderCancelled.findElement(By.cssSelector(".switch")).click();
		
		//This Element is inside single shadow DOM
		Thread.sleep(1000);
		SearchContext Completed = driver.findElement(By.cssSelector("#orderCompletedSwitch")).getShadowRoot();
		Thread.sleep(1000);
		Completed.findElement(By.cssSelector(".switch")).click();
		
		//This Element is inside single shadow DOM.
		SearchContext shadow = driver.findElement(By.cssSelector("saf-icon[role='presentation'][appearance='solid']")).getShadowRoot();
		Thread.sleep(1000);
		shadow.findElement(By.cssSelector(".fa-solid.fa-sharp.fa-plus")).click();
		Thread.sleep(4000);
		
		WebElement shadowHost3 = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#helpBtn")));
		SearchContext helpBtn = shadowHost3.getShadowRoot();
		Thread.sleep(1000);
		WebElement help = helpBtn.findElement(By.cssSelector(".control"));
		Thread.sleep(1000);
	
		        // Use JS to click the actual element
				JavascriptExecutor js2 = (JavascriptExecutor) driver;
				js2.executeScript("arguments[0].click();", help);
				Thread.sleep(4000);
		
		driver.findElement(By.xpath("//saf-avatar[@appearance='red']")).click();
		Thread.sleep(2000);
		
		//This Element is inside single shadow DOM.
		SearchContext signOut = driver.findElement(By.cssSelector("#signOutBtn")).getShadowRoot();
		Thread.sleep(1000);
		signOut.findElement(By.cssSelector(".control")).click();
	}
}
