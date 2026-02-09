package com.sel.screenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class TimestampScreenShot extends CommonClasss{
	
	@Test
	public void takingTimestampScreenShot() throws IOException {
        driver.get("https://www.redbus.in/");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".//ScreenShot//Logo_"+timeStamp()+".png");
		FileUtils.copyFile(src, dest);
	}
	
	public static String timeStamp() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();
		return dtf.format(now).replace(" ", "_").replace("/", "_").replace(":", "_");
  }

}
