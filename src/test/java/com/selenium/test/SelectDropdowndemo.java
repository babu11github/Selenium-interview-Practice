package com.selenium.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class SelectDropdowndemo extends CommonClasss {
	
	@Test
	public void selectDropDown() throws InterruptedException {
		driver.get("https://testautomationpractice.blogspot.com/");
		//1.Select Drop Down (By using select class we can handle the select type of drop downs)
		WebElement dropCountry = driver.findElement(By.xpath("//select[@id='country']"));
		Select drpCountry1 = new Select(dropCountry);
		drpCountry1.selectByVisibleText("India");
		Thread.sleep(3000);
		
		//2.Select how many options in drop down
		List<WebElement> options = drpCountry1.getOptions();
		
		System.out.println("Number of options in dropdown  :" +" " + options.size());
		Thread.sleep(3000);
		
		//print options in console
		for(WebElement op : options) {
			System.out.println(op.getText());
			Thread.sleep(3000);
			
		}
		
	}
	
}

//How to select value from Dropdown without using Select class, Becuase in have dropdown as listbox in the span not select?

/*
 * Actions action = new Actions(driver); WebElement optionsList =
 * driver.findElement(By.xpath("//span[contains(@class, 'k-dropdown-wrap')]"));
 * action.moveToElement(optionsList);
 * 
 * List<WebElement> options =
 * driver.getElemets(By.xpath("//span[contains(@class, 'k-input')]"));
 * for(WebElement option : options) { 
 *  if (option.getText().equals("Texas")) {
 * option.click(); } }
 */