package com.practice;

import org.testng.annotations.Test;

public class LearningTimeout {
	//time duration provided for execution is 1 seconds
	@Test(timeOut = 1000)
	public void meth() throws InterruptedException
	{
		//waiting for 3 second
		Thread.sleep(3000);
	}

}
