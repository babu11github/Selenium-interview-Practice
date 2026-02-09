package com.selnium.locators.xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;


public class SeleniumLocators extends CommonClasss {
	@Test
	public void allElementsInSelenium() {
		
      driver.get("https://www.saucedemo.com/");
      
      //1.id
      WebElement username = driver.findElement(By.id("user-name"));
      username.sendKeys("standard_user");
      
      //2.name
      WebElement password = driver.findElement(By.name("password"));
      password.sendKeys("secret_sauce");
      
      //3.Class name
      WebElement loginBtn = driver.findElement(By.className("submit-button"));
      loginBtn.click();
      
      //4.tagname
      WebElement firstTitle = driver.findElement(By.tagName("span"));
      System.out.println("page heading  :"+  firstTitle.getText());
      
      //5.linkText
      WebElement twitterElement = driver.findElement(By.linkText("Twitter"));
      System.out.println("twitterLink  :"+  twitterElement.getAttribute("href"));
      
      //6.PartiallinkText
      WebElement facebookElement = driver.findElement(By.partialLinkText("Face"));
      System.out.println("facebookLink  :"+  facebookElement.getAttribute("href"));
      
     //7.cssSelctor
      WebElement menuBtn = driver.findElement(By.cssSelector("#react-burger-menu-btn"));
      menuBtn.click();
      
      //8.xpath
      WebElement logOutBtn = driver.findElement(By.xpath("//a[text()='Logout']"));
      logOutBtn.click();
      
      
      //Xpath Types
      
      //1.Absolute xpath : Full path from the root(html) to the element
      //html/body/div[1]/form/input[1]
      
      //2.Relative xpath : starts from anywhere in the DOM(not root)
      //input[@id='username']
      
      //3.Attribute based Xpath  : Uses attributes to locate element
      //button[@name='login']
      
      //4.Contains() Xpath : matches part of an attribute value
      //div[contains(@class,"header")]
      
      //5.Text() path : Locates element using visible text.
      //button[text()="Submit"]
      
      //6.Starts-with() Xpath : Matches attribute values that start with specific text
      //input[starts-with(@id,"user")]
      
      //7.index based xpath : When multiple elements match,pick by index
      // (//input[@type="text"])[1]
      
      //8.Wildcard (*) Xpath : Selects elements without specifying tag name
      //*[@id="loginBtn"]
      
      //9.OR & AND Conditions : Combine multiple elements for precision
      //input[@type ="text" and @name="username"]
      
      //10.Xpath with last() : Selects the last matching element
      //(//div[@class="item"])[last()]
      
      //11.Xpath with position() : Selects elements at a specific position 
      //(//tr//td)[position()=3]
      
      //12.Xpath with not() : Excludes elements with certain conditions
      //input[not(@type="hidden")]
      
      //13.Xpath with normalize-space()  : ignores leading/trailing spaces in text
      //button[normalizespace(text())="Login"]
      
      //14.Xpath with ancestor / parent : Navigate upward in the DOM
      //span[@id="child"]/ancerstor::div
      
      //15.Xpath with following /preceding : //Navigate sibling relationships.
      //label[text()="Email"]/following::input[1]
      
      //16.Xpath with following-sibling /preceding-sibling : Find elements at the same level in DOM
      //h2[text()="Section"]/following-sibling::p
      
      //17. Xpath with self  : Selects the current node itself
      //div[@class="container"]//self::div
      
      //18.Xpath with desendent : Selects all children & nested elements
      //div[@id="main"]/descendent::a
      
      //19.Xpath with child nodes
      //ul[@id="menu"]/child::li
      
      //20.Xpath with starts- with() and contains combination : for dynamic attribute that change partially
      //input[starts-with(@id,"user") and contains(@name,"field")]
      
      //21.Matches with Regex(Xpath 2.0) : For flexible regex-based healing
      //input[matches(@id,'user.*')]
      
      
      
      
      
      
      
      
      
      
      
 }
}