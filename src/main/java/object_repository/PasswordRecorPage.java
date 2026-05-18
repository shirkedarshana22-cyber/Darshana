
package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PasswordRecorPage {
	
	public WebDriver driver;
	public PasswordRecorPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="Email")
	private WebElement yourEmailAddreeTextField;
	
	@FindBy(name="send-email")
	private WebElement recoverButton;
	
	@FindBy(className="result")
	private WebElement recoveryMessage;
	
	public WebElement getYourEmailAddreeTextField() {
		return yourEmailAddreeTextField;
	}

	public WebElement getRecoverButton() {
		return recoverButton;
	}

	public WebElement getRecoveryMessage() {
		return recoveryMessage;
	}

	//Business Logic
	public void sendPasswordRecovery(String validEmail)
	{
		yourEmailAddreeTextField.sendKeys(validEmail);
		recoverButton.click();
	}
	public String fetchRecoveryMessage()
	{
		return recoveryMessage.getText();
		
	}

}
