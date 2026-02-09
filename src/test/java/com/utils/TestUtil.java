package com.utils;

import java.util.ArrayList;

import com.selenium.testng.Xls_Reader;

public class TestUtil {
	public static Xls_Reader reader;
	
	public static ArrayList<Object[]> getDataFromXl() {
		
		ArrayList<Object[]> mydata = new ArrayList<Object[]>();
		
	try {
		reader =new Xls_Reader("C:\\Users\\ux015184\\eclipse-workspace\\Selenium\\src\\test\\java\\com\\testdata\\fbtestdata.xlsx");
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	
	for(int rownum = 2;rownum<=reader.getRowCount("Details");rownum++) {
		
		String username=reader.getCellData("Details","username", rownum);
		String password=reader.getCellData("Details","password", rownum);
		
		Object ob[] = {username,password};
		mydata.add(ob);
	}
		
		
		return mydata;
		
		
		
	}

}
