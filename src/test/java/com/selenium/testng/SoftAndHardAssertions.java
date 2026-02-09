package com.selenium.testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Slenium.Concepts.CommonClasss;

public class SoftAndHardAssertions extends CommonClasss{

	//Hard Assertion: A hard assertion immediately stops test execution when a condition fails

	@Test(priority = 1)
	public void openApplication() {

		Assert.assertEquals(12, 13);
	}

	@Test(priority = 2)
	public void testApplication() {
		System.out.println("TestApplication started");
		Assert.assertEquals(12, 13,"Dropdown count not match please check with developer");
		System.out.println("TestApplication Complted");
	}

	@Test(priority = 3)
	public void closeApplication() {
		System.out.println("closeApplication started");
		Assert.assertEquals("Hello", "Hello","Words does not match raise a bug");
		System.out.println("TestApplication Completed");
	}


	//A soft assertion allows a test to continue running even if an assertion fails
	@Test(priority = 4)
	public void softAssertionTest() {
		SoftAssert assertion = new SoftAssert();
		System.out.println("softAssertion started");
		assertion.assertEquals(12, 13,"Count does not match");
		System.out.println("softAssertion Complted");
		assertion.assertAll();
	}
}

