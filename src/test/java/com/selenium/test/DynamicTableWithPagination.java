package com.selenium.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class DynamicTableWithPagination extends CommonClasss{
	
	@Test
	public void dynamicTableHandle() throws InterruptedException {
		driver.get("https://testautomationpractice.blogspot.com/");
		//find total no.of pages
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']//li/a"));
		int total_Pages = pages.size();
		System.out.println("Total Pages  :" + total_Pages);
		System.out.println("---------------------------------------------------------------------------");
		
		//loop through each page
		for(int p=1;p<=total_Pages;p++) {
			driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()="+p+"]")).click();
			Thread.sleep(3000);
		}
		
		//Get all rows from current page
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
		for(WebElement row:rows) {
			String rowText = row.getText();
			System.out.println(rowText);
		}
	}
	
}
