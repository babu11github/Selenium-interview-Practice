package com.selenium.testng;

import java.util.ArrayList;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utils.TestUtil;

import Slenium.Concepts.CommonClasss;

public class FbLoginXlDataProvider extends CommonClasss{
	
	@DataProvider
	public Iterator<Object[]> getTestData() {
		ArrayList<Object[]> testData = TestUtil.getDataFromXl();
		return testData.iterator();
		
		
	}
	@Test(dataProvider="getTestData")
	 public void fbLoginPageTest(String username,String password) {
		driver.get("https://www.facebook.com/");	
		
		driver.findElement(By.xpath("//input[@id='email']")).clear();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(username);
		
		driver.findElement(By.xpath("//input[@id='pass']")).clear();
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys(password);
		
		}
	}

