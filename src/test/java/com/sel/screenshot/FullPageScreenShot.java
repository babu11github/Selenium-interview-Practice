package com.sel.screenshot;

import java.io.IOException;

import org.testng.annotations.Test;

import com.assertthat.selenium_shutterbug.core.Capture;
import com.assertthat.selenium_shutterbug.core.Shutterbug;

import Slenium.Concepts.CommonClasss;

public class FullPageScreenShot extends CommonClasss{
	
	@Test
	public void takingFullPageScreenShot() throws IOException {
		driver.get("https://automationstepbystep.com/");
		
		Shutterbug.shootPage(driver, Capture.FULL, true).save(".\\ScreenShot\\");

   }
}
