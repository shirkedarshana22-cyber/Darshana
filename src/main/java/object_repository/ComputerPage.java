package object_repository;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputerPage {
	WebDriver driver;
	public ComputerPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(partialLinkText = "Desktops")
	private WebElement desktopLink;
	//getter method
	public WebElement getDesktopLink() {
		return desktopLink;
	}
	
	//business logic
	public void clickOnDesktopsLink()
	{
		desktopLink.click();
	}
}
