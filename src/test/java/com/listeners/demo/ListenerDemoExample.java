package com.listeners.demo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerDemoExample implements ITestListener{
	
	    @Override
	    public void onTestFailure(ITestResult result) {
	       
	    	System.out.println("Testcase failed and details are :"+result.getName());
	        
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	    	System.out.println("Testcase skipped and details are :"+result.getName());
	        
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	    	System.out.println("Testcase started and details are :"+result.getName());
	        
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        
	    	System.out.println("Testcase success and details are :"+result.getName());
	    }
	    
	    @Override
	    public void onFinish(ITestContext text) {
	        
	        
	    }

	    @Override
	    public void onStart(ITestContext text) {
	        
	        
	    }

	    @Override
	    public void onTestFailedButWithinSuccessPercentage(ITestResult text) {
	        
	        
	    }

	}
	 
