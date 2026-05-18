package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="removefromcart")
	private WebElement removeProduct;
	
	@FindBy(id="termofservice")
	private WebElement termsAndCondition;

	@FindBy(id="checkout")
	private WebElement checkoutButton;
	public WebElement getRemoveProduct()
	{
		return removeProduct;
	}

	public WebElement getTermsAndCondition()
	{
		return termsAndCondition;
	}
	public WebElement getCheckoutButton()
	{
		return checkoutButton;
	}
	//Business logic
	public void clickOnCheckoutButton()
	{
		termsAndCondition.click();
		checkoutButton.click();
	}
}
