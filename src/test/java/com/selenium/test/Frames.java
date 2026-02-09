package com.selenium.test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class Frames extends CommonClasss {

	@Test
	public void verifyFrames() throws Exception { 

		driver.get("https://selenium.dev/selenium/docs/api/java/");
		//driver.switchTo().frame(0);
		driver.findElement(By.linkText("org.openqa.selenium")).click();
		Thread.sleep(200);
		//driver.switchTo().defaultContent();
		//driver.switchTo().frame(1);
		driver.findElement(By.xpath("//button[text()='Classes']")).click();
		
		//driver.findElement(By.linkText("AbstractAnnotations")).click();
		System.out.println("method1 : " +"Frames page");
		Thread.sleep(3000);


	}

	@Test
	public void verifyFrames1() throws Exception { 
		driver.get("https://www.spicejet.com/");
		System.out.println("method2 : " +"SpiceJet login page");
		Thread.sleep(4000);
	}

	@Test
	public void verifyFrames2() throws InterruptedException { 
		driver.get("https://jqueryui.com/droppable/");
		System.out.println("method3 : " +"jqueryui login page");
		Thread.sleep(4000);
	}

}
