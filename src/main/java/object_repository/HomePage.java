
package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Log in")
	private WebElement loginlink;
	
	@FindBy(xpath="div[@class='header-links']/..//a[@class=''account']")
	private WebElement myAccountLink;
	
	@FindBy(linkText="Log out")
	private WebElement logoutlink;
	
	@FindBy(linkText="Register")
	private WebElement registerLink;
	
	@FindBy(partialLinkText ="Computers")
	private WebElement computersLink;
	
	
	//getter

	public WebElement getLoginlink() {
		return loginlink;
	}

	public WebElement getMyAccountLink() {
		return myAccountLink;
	}

	public WebElement getLogoutlink() {
		return logoutlink;
	}
	
	//business logic
	public void clickOnLoginLink()
	{
		loginlink.click();
	}
	public void clickOnMyAccountLink()
	{
		myAccountLink.click();
	}
	public void clickOnLogoutLink()
	{
		logoutlink.click();
	}

	public WebElement getRegisterLink() {
		return registerLink;
	}

	public WebElement getComputersLink() {
		return computersLink;
	}
	
	public void clickOnComputerLink()
	{
		computersLink.click();
	}
	
}
