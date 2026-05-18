package com.demowebshop.computers;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Com.demowebshop.generic_Utility.Base_Class;
import Com.demowebshop.generic_Utility.Fileutility;
import Com.demowebshop.generic_Utility.WebDriverUtility;
import object_repository.BuildYourOwnComputer;
import object_repository.ComputerPage;
import object_repository.DesktopPage;
import object_repository.HomePage;
public class DarshanaDesktop extends Base_Class{

	
		@Test(groups= {"Regression", "Smoke"})
		public void addProductToCard() {
			//Launching the broswer
			//WebDriver driver=new ChromeDriver();
			WebDriver driver=null;
			//Reading data from properties file
			Fileutility fu=new Fileutility();
			String browser=fu.fetchDataFromPropertyFile("Browser");
			String url=fu.fetchDataFromPropertyFile("URL");
			
			//Launching the browser
			if(browser.contains("chrome"))
			{
				driver= new ChromeDriver();
				
			}else if(browser.contains("firefox"))
			{
				driver=new FirefoxDriver();
			}else if(browser.contains("edge"))
			{
				driver=new EdgeDriver();
			}
			
			//driver.manage().window().maximize();
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			//driver.get("https://demowebshop.tricentis.com/");
			WebDriverUtility wdu=new WebDriverUtility();
			wdu.maximizeBrowser(driver);
			wdu.addGlobalWaitToPage(driver, 15);
			wdu.openWebPage(driver, url);
			
			
			// click computer
			//driver.findElement(By.partialLinkText("Computers")).click();
			HomePage hp=new HomePage(driver);
			hp.clickOnComputerLink();
			
			
			//click on desktop
			//driver.findElement(By.partialLinkText("Desktops")).click();
			ComputerPage cp=new ComputerPage(driver);
			cp.clickOnDesktopsLink();
			
			//sort name A to Z
			//Select sortBy=new Select(driver.findElement(By.id("products-orderby")));
			//sortBy.selectByValue("https://demowebshop.tricentis.com/desktops?orderby=5");
			//select 4 page
			//Select displayPerPage=new Select(driver.findElement(By.id("products-pagesize"))); 
			//displayPerPage.selectByContainsVisibleText("4");
			//add to card
			//driver.findElement(By.xpath("//div[@data-productid='16']//input")).click();
			
			DesktopPage desp=new DesktopPage(driver);
			desp.performAddToCartForBuildYourOwnComputer();
			
			//HDD 400
			//driver.findElement(By.id("product_attribute_16_3_6_19")).click();
			//add to card into the page
			//driver.findElement(By.id("add-to-cart-button-16")).click();
			BuildYourOwnComputer bcp=new BuildYourOwnComputer(driver);
			bcp.chooseHddAndAddToCart();
			
			//add to the shopping card
			//driver.findElement(By.linkText("Shopping cart")).click();
			hp.cli
			
			
			//verify
			String Expectedproductname="Build your own computer";
			String Actualproductname sp=driver.findElement(By.cssSelector("[class='product-name']")).getText();
			if(sp.Actualproductname.contains(Expectedproductname))
			{
				System.out.println("pass");
			}else
			{
				System.out.println("Fail");
			}
			
		}

	}



