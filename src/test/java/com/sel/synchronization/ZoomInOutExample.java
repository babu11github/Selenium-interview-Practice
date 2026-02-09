package com.sel.synchronization;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class ZoomInOutExample extends CommonClasss{
	
	@Test
	public void zoomInAndOut() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//ZoomIn
		js.executeScript("document.body.style.zoom='150%'");
		Thread.sleep(2000);
		
		//ZoomOut
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(2000);
		
		//reset to 100%
		js.executeScript("document.body.style.zoom='100%'");
		Thread.sleep(2000);
		
	}

}
