package object_repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage {
	@FindBy(id="gender-mail")
	private WebElement selectedGender;

	public WebElement getSelectedGender() {
		return selectedGender;
	}
	
}
