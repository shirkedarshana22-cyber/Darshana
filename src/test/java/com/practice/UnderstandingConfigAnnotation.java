package com.practice;

import org.testng.annotations.Test;

public class UnderstandingConfigAnnotation extends SampleBaseClass{
	@Test
	public void addUser()
	{
		System.out.println("----adding a user-----");
	}
	@Test
	public void editUser()
	{
		System.out.println("-----aditing an user details");
	}

}
