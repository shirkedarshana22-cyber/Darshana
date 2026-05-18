package com.demowebshop.login;
	import java.io.File;
	import java.io.IOException;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.io.FileHandler;
	import org.testng.Reporter;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;
	import com.demowebshop.generic_Utility.BaseClass;
	import object_repository.HomePage;
	import object_repository.LoginPage;
	import object_repository.MyAccountPage;
	import object_repository.PasswordRecorPage;

import Com.demowebshop.generic_Utility.Base_Class;

	@Listeners(com.demowebshop.generic_utility.ListnersImplementation.class)
	public class LoginTest_Sir extends Base_Class {
		
		
		@Test(groups = {"Regression","Smoke"})
		public void loginAsValidUserTest() throws IOException{
			wdu.openWebPage(driver, url);	
			//POM Classes objects
			HomePage hp=new HomePage(driver);
			LoginPage lp=new LoginPage(driver);
			MyAccountCustomerInfoPage acp=new MyAccountCustomerInfoPage(driver);
			//Click on login link
			hp.clickOnLoginLink();
			//Enter valid emailid and password
			lp.loginAsValidUser(email, password);
			//Click on the account link
			hp.clickOnMyAccountLink();
			//Verify if user is navigated to "My Account" page.
			WebElement pageName = acp.getPageHeader();
			if (pageName.isDisplayed()) {
				Reporter.log("Account created status: Pass", true);
			} else {
				Reporter.log("Account created status: Fail", true);
				TakesScreenshot ts=(TakesScreenshot) driver;
				File temp = ts.getScreenshotAs(OutputType.FILE);
				File perm=new File("./ScreenShotOnFailure/login.png");
				FileHandler.copy(temp, perm);
			}
			//Click on logout link
			hp.clickOnLogoutLink();
			//Verify if user is able to navigate back to home page
			String actualTitle = wdu.fetchTitleOfCurrentWebpage(driver);
			if (actualTitle.equals(fu.fetchDataFromKeyOfPropertyFile("ExpectedTitle"))) {
				Reporter.log("The test case status: Pass", true);
			} else {
				Reporter.log("The test case status: Fail", true);
			}
		}
		
		@Test(groups = "System")
		public void forgotPassword() {

			HomePage hp=new HomePage(driver);
			LoginPage lp=new LoginPage(driver);
			PasswordRecoveryPage prp=new PasswordRecoveryPage(driver);
			
			hp.clickOnLoginLink();
			lp.clickForgotPassword();
			prp.recoverPassword(email);
			//Validation
			String expectedMessage="Email with instructions has been sent to you.";
			if (expectedMessage.contains(prp.fetchRecoveryMessage())) {
				Reporter.log("Test case: Pass", true);
			} else {
				Reporter.log("Test case: Fail", true);
			}
		}

	}

}
