package com.selenium.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class WindowNavigation extends CommonClasss{
	
	@Test
	public void windowHandleNavigationTest() throws InterruptedException {
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("selenium");
		driver.findElement(By.xpath("//*[@class='wikipedia-search-button']")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']/div/a"));
		System.out.println("Size of the links  :"+links.size());
		
		String mainWindow = driver.getWindowHandle();
		
		for(WebElement link:links) {
			link.click();
		}
		
		Set<String> Windows = driver.getWindowHandles();
		List<String> handles = new ArrayList<String>(Windows);
		for(String Handles : Windows) {
		driver.switchTo().window(Handles);
		System.out.println(driver.getTitle());
		System.out.println();
		}
		for(int i=handles.size()-1;i>=0;i--) {
			String windowId = handles.get(i);
			driver.switchTo().window(windowId);
			Thread.sleep(10000);
			if(!windowId.equals(mainWindow)) {
				System.out.println(driver.getTitle());
			};
		}
		
	}

}
