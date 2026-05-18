package com.demowebshop.login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Com.demowebshop.generic_Utility.Base_Class;
import Com.demowebshop.generic_Utility.Fileutility;
import Com.demowebshop.generic_Utility.WebDriverUtility;
import object_repository.LoginPage;
import object_repository.MyAccountPage;

public class LoginUsingValidCredentialsTest extends Base_Class {

	private WebElement myaccoutLe;
	@Test
	public void loginAsValidUser()
	{
	LoginPage lp=new LoginPage(driver);
	MyAccountPage acp=new MyAccountPage(driver);
	
	hp.clickOnLoginLink();
	lp.enterValidCredentialsAndLogin(email,password);
	hp.clickOnMyAccountLink();
	WebElement myaccountele=acp.getPageHeader();
	
	//WebElement myaccoutLe;
	
	
	/*3. click on login link
	driver.findElement(By.linkText("Log in")).click();
	
	//4. enter an email and password
	driver.findElement(By.id("Email")).sendKeys("darshana.shirke22@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Jiya@99677");
	
	//5. click on login button
	driver.findElement(By.cssSelector("[value='Log in']")).click();
	
	//6. click on acoount link(email name link)
	driver.findElement(By.xpath("//div[@class='header-links']/..//a[@class='account']")).click();
	
	//7. verify if user is naviagted to my account page
	WebElement myaccoutLe = driver.findElement(By.xpath("//div[@class='page-title']"));*/
	
	if(myaccoutLe.isDisplayed())
	{
		System.out.println("the my accout page is displayed: Pass");
	}
		else
		{
			System.out.println("the my count page is displayed: Fail");
	}
	/*//8. click on logout link
	driver.findElement(By.linkText("Log out")).click();*/
	//9. verify if user is navigated to home page
	String expectedtitle="Demo Web Shop";
	String actualTitle=driver.getTitle();
	
	hp.clickOnLogoutLink();
	if(actualTitle.equals(expectedtitle))
	{
		System.out.println("the test case status: pass");
	}
		else
		{
			System.out.println("the test case status: Fail");
	}
	
		
	//	driver.quit();
	wdu.quitFromTheBrowser(driver);

	}
	//forget password on demoworkshop
	@Test(groups="Smoke")
	public void recoverPassword extends Base_Class()
	{
	Fileutility fu=new Fileutility();
	String browser = fu.fetchDataFromPropertyFile("Browser");
	String url=fu.fetchDataFromPropertyFile("URL");
	
	WebDriver driver=null;
	if(browser.contains("chrome"))
	{
		
	}
	}
}

