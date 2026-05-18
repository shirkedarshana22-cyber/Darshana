package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterResultPage {
	
	public WebDriver driver;
	
	public RegisterResultPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[class='result']")
	private WebElement successText;
	
	//getter
	public WebElement getSuccessText() {
		return successText;
	}

	//business logic
	public String fetchTextOfSucessMessage()
	{
		return successText.getText();
	}
}

