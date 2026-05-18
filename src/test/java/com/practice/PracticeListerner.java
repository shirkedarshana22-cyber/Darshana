package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Com.demowebshop.generic_Utility.ListenerImplemention.class)
public class PracticeListerner {
	@Test
	public void testMethod1()
	{
	Reporter.log("Executing text method 1",true);	
	}
	@Test
	public void testMethod2()
	{
		Reporter.log("Executing text method 1",true);
	}

}
