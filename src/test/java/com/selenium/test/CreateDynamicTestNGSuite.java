package com.selenium.test;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import org.testng.TestNG;
import org.testng.annotations.Test;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import com.utils.FileNameConstants;

public class CreateDynamicTestNGSuite {
    @Test
	public void  testRun(){
		//1.create testNG object
		TestNG testNG = new TestNG();
		
		//2.create suite object
		XmlSuite xmlSuite =  new XmlSuite();
		xmlSuite.setName("Suite1");
		xmlSuite.setParallel(XmlSuite.ParallelMode.METHODS);
		xmlSuite.setThreadCount(5);
		xmlSuite.setVerbose(2);
		
		//3.create test object
		XmlTest xmltest = new XmlTest(xmlSuite);
		xmltest.setName("TestName");
		xmltest.setPreserveOrder(true);
		
		//4.create class object
		XmlClass xmlClass = new XmlClass("com.selenium.test.Frames");
		
		//add all test methods
		List<XmlInclude> allMethods = new ArrayList<XmlInclude>();
		//allMethods.add(new XmlInclude("verifyFrames"));
		//allMethods.add(new XmlInclude("verifyFrames1"));
		//allMethods.add(new XmlInclude("verifyFrames2"));
		
		        Fillo fillo = new Fillo();
				Recordset recordset = null;
				com.codoid.products.fillo.Connection connection = null;
				
				try {
					connection = fillo.getConnection(FileNameConstants.EXCEL_TEST_DATA);
					String query = "select * from Sheet1";
					recordset = connection.executeQuery(query);
					while (recordset.next()) {
						if (recordset.getField("Run").equals("Yes")) {
							allMethods.add(new XmlInclude(recordset.getField("TestMethod")));
						}
						
					}
				} catch (Exception e) {
					
				}
				//connection.close();


		
		xmlClass.setIncludedMethods(allMethods);
		xmltest.getClasses().add(xmlClass);
		
		//add suite files if multiple
		List<XmlSuite> suiteList = new ArrayList<XmlSuite>();
		suiteList.add(xmlSuite);
		
		testNG.setXmlSuites(suiteList);
		testNG.run();
		
		 }
}
