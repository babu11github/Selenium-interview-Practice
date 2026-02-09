package com.sel.screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class NormalScreenShot extends CommonClasss {
	@Test
	public void takingNormalPageScreenShot() throws IOException {
		driver.get("https://www.redbus.in/");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".//ScreenShot//normalSreenShot.png");
		FileUtils.copyFile(src, dest);
		
	}

}
