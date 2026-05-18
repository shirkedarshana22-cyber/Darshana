package com.practice;

import org.testng.annotations.Test;

class ForPracticeTwoClass extends SampleBaseClass
{
	@Test
	public void print()
	{
		System.out.println("---m1----");
	}
	@Test
	public void addPageToPrint()
	{
		System.out.println("----m2----");
	}	
}

class Printout extends SampleBaseClass
{
	@Test
	public void Test1()
	{
		System.out.println("---m3----");
	}
	@Test
	public void test2()
	{
		System.out.println("----m4----");
	}		
}
