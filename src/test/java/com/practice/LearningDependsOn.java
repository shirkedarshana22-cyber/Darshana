package com.practice;

import org.testng.annotations.Test;

public class LearningDependsOn {
	
	@Test
	public void parents()
	{
		System.out.println("-------Parents are parenting------");
	}
	@Test(dependsOnMethods="parents")
	public void children()
	{
		System.out.println("-------childern are annoying------");
	}
	@Test(dependsOnMethods= {"parents","children"})
	public void grandParents()
	{
		System.out.println("-------grandparents are playing with children------");
	}
	

}
