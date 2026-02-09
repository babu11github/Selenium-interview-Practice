package com.selenium.test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class AutomationSenariosTest extends CommonClasss {

	//@Test
	public void multipleWindowsHandleTest() throws Exception {

		driver.get("https://the-internet.herokuapp.com/");
		//Web element used -multiple window
		//Scenario-1 Clink link -->new tab/window opens --> Switch --> verify heading --> close --> back to parent window

		String parent = driver.getWindowHandle();
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.linkText("Click Here")).click();

		//switch to child window/tab
		for(String handle : driver.getWindowHandles()) {
			if(!handle.equals(parent)) {
				driver.switchTo().window(handle);
				break;
			}
		}

		//Validate content in new window
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h3")));
		System.out.println("child window heading :" + heading.getText());

		//close child window
		driver.close();
		driver.switchTo().window(parent);
		System.out.println("Back parent window heading :" + driver.getTitle());
		driver.navigate().back();
		System.out.println("======================================");

		//Web element Used  Hover
		//Scenario -2 Hover over user card,verify name appears,click "View Profile"
		driver.findElement(By.linkText("Hovers")).click();
		Actions actions = new Actions(driver);
		//Hover on the first user image
		WebElement imgElement = driver.findElement(By.xpath("//img[position()=1]"));
		String altText = imgElement.getAttribute("alt");
		System.out.println(altText);
		actions.moveToElement(imgElement).perform();
		driver.navigate().back();
		System.out.println("======================================");

		//Web element used - Web table
		//Scenario -3 in a user table,find a row last name and extract email + due amount.
		driver.findElement(By.linkText("Sortable Data Tables")).click();
		WebElement table = driver.findElement(By.id("table1"));
		List<WebElement> rows  = table.findElements(By.cssSelector("tbody tr"));
		String targetLastName = "Doe";
		String emailFound = null;
		String dueFound = null;
		for(WebElement row : rows) {
			String lastName = row.findElement(By.cssSelector("td:nth-child(1)")).getText();
			if(lastName.equalsIgnoreCase(targetLastName)) {
				emailFound = row.findElement(By.cssSelector("td:nth-child(3)")).getText();
				dueFound = row.findElement(By.cssSelector("td:nth-child(4)")).getText();
				break;
			}

		}
		System.out.println("Email for :"+targetLastName+" : "+emailFound);
		System.out.println("Due for :"+targetLastName+" : "+dueFound);
		//Simple validation example
		if(emailFound ==null) throw new RuntimeException("Row not found for last name :"+targetLastName);
		System.out.println("Web table scenario done");
		driver.navigate().back();
		System.out.println("======================================");
		Thread.sleep(2000);
		//Web Element Used --> Alerts
		//Scenario-4 --> Create an alert and accept
		//Wait until any element is present 
		wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//Trigger an alert on this page
		js.executeScript("alert('This is a practice alert on the selenium web from page');");
		//wait for an alert to be present
		Alert al = wait.until(ExpectedConditions.alertIsPresent());
		//read alert text
		System.out.println("alert text : "+al.getText());
		//Accept the alert
		Thread.sleep(2000);
		al.accept();
		System.out.println("======================================");


	}

	//Web Element used -File upload
	//Scenario-5 --> User need to upload a document 
	//@Test
	public void fileUploadTest() {
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement inputFileElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='my-file']")));
		String filePath = "C:\\Users\\X015184\\OneDrive - Thomson Reuters Incorporated\\Desktop\\AutomationStatus.xlsx";
		inputFileElement.sendKeys(filePath);
		String value = inputFileElement.getAttribute("value");
		System.out.println("File input value  : " + value);
		WebElement buttonSubmitElement = driver.findElement(By.xpath("//button[contains(text(),'Submit')]"));
		buttonSubmitElement.click();

	}

	//Web Element used - Tool tip
	//Scenario-6 --> Locate the first text input,set a tool tip by using JS , hover the message and get attribute value
	//@Test
	public void toolTipTest() {
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		WebElement myTextId = driver.findElement(By.id("my-text-id"));
		myTextId.click();
		//if element has no title ,we add one so we can practice tool tip
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('title','Enter your name here');",myTextId);
		Actions actions = new Actions(driver);
		actions.moveToElement(myTextId).perform();
		String toolTipText = myTextId.getAttribute("title");
		System.out.println("Tooltip text : " + toolTipText);

	}

	//Web Element used - Frames
	//Scenario- --> Switch to main resultnframe.Switch back to the main result frame
	@Test
	public void hadleFramesTest() {
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");
	    //First frame
		driver.switchTo().frame("iframeResult");
		System.out.println("Switched to result frame");
		
		//Nested frame
		driver.switchTo().frame(driver.findElement(By.tagName("iframe")));
		System.out.println("Switched to Nested inner Frame");
		
		//Perform action inside the nested frame
		String headerText = driver.findElement(By.tagName("h1")).getText();
		System.out.println("Text inside nested frame : " + headerText);
		
		//switch all the way back to the main page 
		driver.switchTo().defaultContent();
		System.out.println("Back to main page . Title is : " + driver.getTitle());
		
	}

	}
