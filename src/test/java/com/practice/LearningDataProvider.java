package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataProvider {
	@Test(dataProvider ="Register_New_User_Data")
	public void readDataFromDataProvider(String name,int age)
	{
		Reporter.log("my name is "+name+"and my age is"+age, true);
	}
	@DataProvider(name="DemoData")
	public Object[][] getData()
	{
	//return new Object[][]
				//{ {"Reshab",27},{"Chetan",24},{"Sneha",25} };
		 Object[][] data = new Object[][] {
			 {"darshana",33},
			 {"Kajal",34},
			 {"Kiran",36}
		 };
		 return data;
	}

	@Test(dataProvider ="RegisterNewData")
	public Object[][] printData(String fn,String ln,String email1,String email2,String password)
	{
		
		 System.out.println(fn+" "+ln+" "+email1+" "+email2+" "+password+" ");
		 return null;
	}
	
}
