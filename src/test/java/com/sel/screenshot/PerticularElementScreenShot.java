package com.sel.screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class PerticularElementScreenShot extends CommonClasss{
     @Test
    public void takingPerticularElementScreenShot() throws IOException {
	driver.get("https://www.redbus.in/");
	
	//WebElement
	WebElement logo = driver.findElement(By.cssSelector
    ("#root > div.fixedHeader__ind-common-header-module-scss-C9kSw > header > div > img"));
	
	TakesScreenshot ts = (TakesScreenshot)logo;
	File src = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File(".//ScreenShot//redbusLogo.png");
	FileUtils.copyFile(src, dest);
     }
}
