package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataProvider2 {
@Test(dataProvider = "Data2")
public void fetchData(String name,int num)
{
	Reporter.log(name+" "+num,true);
}

	@DataProvider(name="Data1")
	public Object[][] getData1()
	{
		return new Object[][]
				{
			{"mango","sweet"},{"chikoo","sweet"},{"Grapes","Sour"}
				};
	}
	
	@DataProvider(name="Data2")
	public Object[][] getData2()
	{
		return new Object[][]
				{
			{"Pune","111"},{"Satara","123"},{"Mumbai","123"}
				};
	}
}
