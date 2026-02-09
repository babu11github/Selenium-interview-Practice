package com.selenium.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class ShadowDomExample extends CommonClasss{

//@Test
public void shadowTest() {
	
driver.get("https://your-app.example.com");

// Locate the shadow host
WebElement host = driver.findElement(By.cssSelector("my-component"));

// Get the shadow root
SearchContext shadowRoot = host.getShadowRoot();

// Locate the button inside shadow DOM
WebElement controlButton = shadowRoot.findElement(By.cssSelector("button.control"));

// Click the button
controlButton.click();


//With a stable attribute (recommended)
WebElement host1 = driver.findElement(By.cssSelector("my-component[data-testid='primary-control-host']"));
SearchContext shadowRoot1 = host1.getShadowRoot();
WebElement btn = shadowRoot1.findElement(By.cssSelector("button[data-testid='submit']"));
btn.click();

//Nested shadow roots

/*
 * WebElement host1 = driver.findElement(By.cssSelector("app-shell"));
 * SearchContext root1 = host1.getShadowRoot();
 * 
 * WebElement host2 = root1.findElement(By.cssSelector("nav-bar"));
 * SearchContext root2 = host2.getShadowRoot();
 * 
 * WebElement deepBtn = root2.findElement(By.cssSelector("button.control"));
 * deepBtn.click();
 */

}

@Test
public void testSingleShadowRoot() throws InterruptedException {
    driver.get("https://bonigarcia.dev/selenium-webdriver-java/shadow-dom.html");

    // Wait until the host is present in the regular DOM
    WebElement host = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.presenceOfElementLocated(By.id("content")));

    // Enter the shadow root
    SearchContext shadowRoot = host.getShadowRoot();

    // Query inside shadow root by CSS selector (XPath won't work across shadow boundary)
    WebElement paragraph = shadowRoot.findElement(By.cssSelector("p"));
    
    Thread.sleep(3000);

    Assert.assertTrue(paragraph.isDisplayed(), "Paragraph inside shadow root should be visible.");
    System.out.println("Shadow text: " + paragraph.getText());
}
}
