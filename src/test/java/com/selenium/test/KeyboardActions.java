package com.selenium.test;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class KeyboardActions extends CommonClasss{
	
	@Test
	public void keyboardActionTest() {
		
		driver.get("https://www.facebook.com/");
		
		Actions action = new Actions(driver);
		action.sendKeys("admin");
		action.keyDown(Keys.TAB);
		action.keyUp(Keys.TAB);
		action.sendKeys("password");
		action.keyDown(Keys.ENTER);
		action.keyUp(Keys.ENTER);
		action.build().perform();
		
	}
	
	@Test
	public void keyboardActionTest1() throws InterruptedException {
		
		driver.get("https://www.facebook.com/");
		
		Actions action1 = new Actions(driver);
		action1.sendKeys("admin");
		action1.keyDown(Keys.CONTROL);
		action1.sendKeys("a");
		action1.keyUp(Keys.CONTROL);
		action1.build().perform();
		Thread.sleep(3000);
		
		
	}
}
