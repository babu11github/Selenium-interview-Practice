package com.selenium.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGPriorities {
	public static WebDriver driver;
	@BeforeClass
	public void setUp() {

	    WebDriverManager.chromedriver().setup();
	   //WebDriverManager.chromedriver().version("2.74").setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test(priority = 1)
	public void openApplication() throws InterruptedException {
		
      driver.get("https://the-internet.herokuapp.com/login");
      System.out.println("Open Application");
      String actualTitle = driver.getTitle();
      String exptectedTitle = "The Internet";
      //Assert.assertEquals(actualTitle, exptectedTitle);
      //Assert.assertTrue(actualTitle.contains(exptectedTitle));
      Assert.assertTrue(actualTitle.contains("The Internet"));
      Thread.sleep(2000);
	}

	@Test(priority = 2)
	public void loginTest() throws InterruptedException {
		WebElement usernameEle = driver.findElement(By.id("username"));
		WebElement passwordEle = driver.findElement(By.id("password"));
		WebElement loginBtn = driver.findElement(By.xpath("//button"));
		usernameEle.sendKeys("tomsmith");
		passwordEle.sendKeys("SuperSecretPassword!");
		loginBtn.click();
		Thread.sleep(2000);
	}

	@Test(priority = 3)
	public void printwelcomeMessage() throws InterruptedException {
		
		WebElement wlcmElementMsg = driver.findElement(By.xpath("//*[@id=\"content\"]/div/h4"));
		String wlcmsg = wlcmElementMsg.getText();
		System.out.println(wlcmsg);
		System.out.println("Welcome Message");
		Thread.sleep(2000);
		
	}

	@Test (priority = 4)
	public void logout() throws InterruptedException {
		WebElement logout = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a/i"));
		logout.click();
		Thread.sleep(2000);
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}


}

//1.Priority can be Negative and Zero also and order will be -2,-1,0,1,2
//2.Priority only applies within the same class
//3.if the priority same then if falls back on alphabetical order
//4.DependenceOnMethod take precedence over priority
