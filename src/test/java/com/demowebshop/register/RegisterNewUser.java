package com.demowebshop.register;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import Com.demowebshop.generic_Utility.Base_Class;
import Com.demowebshop.generic_Utility.ExcelUtility;
import Com.demowebshop.generic_Utility.Fileutility;
import Com.demowebshop.generic_Utility.WebDriverUtility;

public class RegisterNewUser extends Base_Class{
	@Test
	public void registeruserNew() throws EncryptedDocumentException, IOException
	{
	//Reading data from excel file
	
		ExcelUtility eu = new ExcelUtility();
		String fn=eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser", 5, 0);
		String ln=eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser", 5, 1);
		String email=eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser", 5, 2);
		String password=eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser", 5, 3);
		
		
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
		
		
	WebDriverUtility wdu = new WebDriverUtility();	
		//WebDriver driver=new ChromeDriver();
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	wdu.minimizeBrowser(driver);
	wdu.addGlobalWaitToPage(driver, 10);
	wdu.openWebPage(driver, url);
	//navigate to application
		driver.get("https://demowebshop.tricentis.com/");
		//click on register link
		driver.findElement(By.linkText("Register")).click();
		//Entering details
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(fn);
		driver.findElement(By.id("LastName")).sendKeys(ln);
		driver.findElement(By.id("Email")).sendKeys(email);
		//String password = String.valueOf(pwd);

		//driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		
		//click on register button
		driver.findElement(By.id("register-button")).click();
		wdu.quitFromTheBrowser(driver);
	}
}
