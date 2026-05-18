package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	public WebDriver driver;

	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="Email")
	private WebElement emailTextField;
	
	@FindBy(id="Password")
	private WebElement passwordTextField;
	
	@FindBy(linkText="Forget password?")
	private WebElement forgetPasswordLink;
	
	@FindBy(css="[value='log in']")
	private WebElement loginButton;

	//getter
	
	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getForgetPasswordLink() {
		return forgetPasswordLink;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	//business logic
	public void enterValidCredentialAndLogin(String validEmail,String ValidPassword)
	{
		emailTextField.sendKeys(validEmail);
		passwordTextField.sendKeys(ValidPassword);
		loginButton.click();
	}
	
}
