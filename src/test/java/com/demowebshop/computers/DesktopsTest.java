package com.demowebshop.computers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DesktopsTest {
	@Test
	public void addProductToCard() {
		//Launching the broswer
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		// click computer
		driver.findElement(By.partialLinkText("Computers")).click();
		//click on desktop
		driver.findElement(By.partialLinkText("Desktops")).click();
		//sort name A to Z
		Select sortBy=new Select(driver.findElement(By.id("products-orderby")));
		sortBy.selectByValue("https://demowebshop.tricentis.com/desktops?orderby=5");
		//select 4 page
		Select displayPerPage=new Select(driver.findElement(By.id("products-pagesize"))); 
		displayPerPage.selectByContainsVisibleText("4");
		//add to card
		driver.findElement(By.xpath("//div[@data-productid='16']//input")).click();
		//add to card into the page
		driver.findElement(By.id("product_attribute_16_3_6_19")).click();
		
		//HDD
		driver.findElement(By.id("add-to-cart-button-16")).click();
		//add to the shopping card
		driver.findElement(By.linkText("Shopping cart")).click();
		//verify
		String Expectedproductname="Build your own computer";
		String Actualproductname =driver.findElement(By.cssSelector("[class='product-name']")).getText();
		if(Actualproductname.contains(Expectedproductname))
		{
			System.out.println("pass");
		}else
		{
			System.out.println("Fail");
		}
		
	}

}
