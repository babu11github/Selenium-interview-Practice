package com.selenium.test;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Slenium.Concepts.CommonClasss;

public class LinksCollector extends CommonClasss{
	@Test
	public void linksCollectTest() throws InterruptedException {
		driver.get("https://www.selenium.dev/");
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		List<String> linkTexts = new ArrayList<>();
		
		for (WebElement link : allLinks ) {
			String text = link.getText().trim();
			if(!text.isEmpty()) {
				linkTexts.add(text);
			}
		}
		Set<String> uniqueLinks = new LinkedHashSet<>(linkTexts);
		System.out.println("Total Links :" + linkTexts.size());
		System.out.println("Unique Links :" + uniqueLinks.size());
		System.out.println("-------- uniqueLinkslinkTexts--------");
		for (String link : uniqueLinks) {
			System.out.println(link);
		}
		
	}
}