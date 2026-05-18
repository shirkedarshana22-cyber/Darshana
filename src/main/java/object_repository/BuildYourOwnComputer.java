package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuildYourOwnComputer {
	public WebDriver driver;
	public BuildYourOwnComputer(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="product_attribute_16_3_6_19")
	private WebElement gb400radioButton;
	
	@FindBy(id="add-to-cart-button-16")
	private WebElement addToCartBildYourOwncomputer;

	@FindBy(linkText="Shopping cart")
	private WebElement shoppingCartLink;
	
	public WebElement getGb400radioButton() {
		return gb400radioButton;
	}

	public WebElement getAddToCartBildYourOwncomputer() {
		return addToCartBildYourOwncomputer;
	}

	public WebElement getShoppingCartLink() {
		return shoppingCartLink;
	}
	
	//business logic
	public void clickOnAddToCartButton()
	{
		gb400radioButton.click();
		addToCartBildYourOwncomputer.click();
	}
}
