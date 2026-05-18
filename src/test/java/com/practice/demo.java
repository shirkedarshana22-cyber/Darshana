package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo {
	@Test
	public void testMethod()
	{
		Reporter.log("View in console", false);
		Reporter.log("Report on console log and Report", true);
	}

}
