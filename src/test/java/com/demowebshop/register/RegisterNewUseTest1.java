
package com.demowebshop.register;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.demowebshop.generic_Utility.Base_Class;
import Com.demowebshop.generic_Utility.ExcelUtility;
import object_repository.RegisterPage;
import object_repository.RegisterResultPage;

public class RegisterNewUseTest1 extends Base_Class{
	@Test
	public void newUserRegisteration() throws IOException
	{
		ExcelUtility eu=new ExcelUtility();
		String fn=eu.fetchDataFromSingleCellInExcelFile("registerNewUser", 5, 0);
		String ln=eu.fetchDataFromSingleCellInExcelFile("registerNewUser", 5, 1);
		String emailpart1=eu.fetchDataFromSingleCellInExcelFile("registerNewUser", 5, 2);
		String emailpart2=eu.fetchDataFromSingleCellInExcelFile("registerNewUser", 5, 3);
		String password=eu.fetchDataFromSingleCellInExcelFile("registerNewUser", 5, 4);
		RegisterPage rp=new RegisterPage(driver);
		RegisterResultPage rrp=new RegisterResultPage(driver);
		hp.clickOnComputerLink();
		rp.registerAsNewUser(fn,ln,emailpart1,emailpart2, password);
		String successMessage=rrp.fetchTextOfSucessMessage();
		if(successMessage.contains("your registration completed"))
		{
			System.out.println("pass");
		}else
		{
			System.out.println("fail");
		}
		
	}

}
