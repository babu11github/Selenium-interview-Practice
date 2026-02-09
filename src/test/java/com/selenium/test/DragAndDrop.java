package com.selenium.test;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class DragAndDrop extends CommonClasss{
	
	@Test
	public void frames() throws Exception { 
		
		driver.get("https://jqueryui.com/droppable/");
		driver.switchTo().frame(0);
		
		Actions ac=new Actions(driver);
		ac.clickAndHold(driver.findElement(By.xpath("//div[@id='draggable']")))
		.moveToElement(driver.findElement(By.xpath("//div[@id='droppable']")))
		.release()
		.build()
		.perform();
		
		//take screen shot
		
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(src, new File("C:\\Users\\ux015184\\eclipse-workspace\\Selenium\\src\\test\\java\\com\\selenium\\test\\Jquery.png"));
		
	}

}
