package com.demowebshop.login;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import Com.demowebshop.generic_Utility.Fileutility;
import object_repository.HomePage;
import object_repository.LoginPage;
import object_repository.PasswordRecorPage;

public class LoginUsingValidCredentialsTest2 
{
	
public void loginAsValidUser() throws IOException
{
//test case: verify that user is able to login and logout with valid credentials
//reading the data using fileutility class
	Fileutility fu = new Fileutility();
	
	
	String url=fu.fetchDataFromPropertyFile(fu.filepath, "URL");
	String email=fu.fetchDataFromPropertyFile(fu.filepath, "URL");
	String password=fu.fetchDataFromPropertyFile(fu.filepath, "URL");
	String title=fu.fetchDataFromPropertyFile(fu.filepath, "URL");
	String url=fu.fetchDataFromPropertyFile(fu.filepath, "URL");
	
	//Launch 
	WebDriver driver=null;
	if(browser.contains("chrome"))
	{
		driver = new ChromeDriver();
	}else if(browser.contains("Firebox"))
	{
		driver=new FirefoxDriver();
	}else if(browser.contains("edge"))
	{
		driver = new EdgeDriver();
	}
	
	
	
	HomePage hp=new HomePage(driver);
	LoginPage lp=new LoginPage(driver);
	
	PasswordRecorPage prp=new PasswordRecorPage(driver);
	wdu.maximizeBroser(driver);
	wdu.addGlobalWaitToPage(driver, 10)
	
}


}
