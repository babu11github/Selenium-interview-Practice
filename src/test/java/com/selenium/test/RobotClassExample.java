package com.selenium.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;


public class RobotClassExample extends CommonClasss {
	
	@Test
	public void fileUploadexample() throws AWTException, InterruptedException {
		
	//1. Navigate to the specified URL
	driver.get("https://demoqa.com/upload-download");
    Thread.sleep(4000);
	//2. Find the "Choose File" button element on the webpage
	WebElement button = driver.findElement(By.xpath("//input[@id='uploadFile']"));

	//3. Use Actions class to move to the "Choose File" button and click on it
	Actions act = new Actions(driver);
	act.moveToElement(button).click().perform();

	//4. Initialize the Robot class (used for simulating keyboard and mouse actions)
	Robot rb = new Robot();
	rb.delay(4000);  // Wait for 2 seconds to ensure the file dialog is open

	//5.Copy the file path to the clipboard
	StringSelection ss = new StringSelection("C:\\Users\\X015184\\OneDrive - Thomson Reuters Incorporated\\Desktop\\AutomationStatus.xlsx");//path which you want to upload the file 
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

	//6.Simulate pressing CTRL + V to paste the copied file path
	rb.keyPress(KeyEvent.VK_CONTROL);
	rb.keyPress(KeyEvent.VK_V);
	rb.keyRelease(KeyEvent.VK_CONTROL);
	rb.keyRelease(KeyEvent.VK_V);

	//7.Simulate pressing ENTER to confirm the file selections
	rb.keyPress(KeyEvent.VK_ENTER);
	rb.keyRelease(KeyEvent.VK_ENTER);

	//8. Print a message to the console indicating that the file has been uploaded
	System.out.println("File Uploaded");
	}
}

