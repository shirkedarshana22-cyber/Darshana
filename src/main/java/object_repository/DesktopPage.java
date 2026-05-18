package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Com.demowebshop.generic_Utility.SelectHelper_Utility;

public class DesktopPage {
	WebDriver driver;
	public DesktopPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="products-orderby")
	private WebElement sortByDropdown;
	
	@FindBy(id="products-pagesize")
	private WebElement displayPerPage;
	
	@FindBy(xpath="//div[@data-productid='16']//input")
	private WebElement buildYourOwnComputerAddToCardButton;
	
	//getter
	public WebElement getSortByDropdown() {
		return sortByDropdown;
	}

	public WebElement getDisplayPerPage() {
		return displayPerPage;
	}

	public WebElement getBuildYourOwnComputerAddToCardButton() {
		return buildYourOwnComputerAddToCardButton;
	}
	
	public void selectAtoZOption()
	{
		SelectHelper_Utility shu=new SelectHelper_Utility(sortByDropdown);
		shu.selectOptionFromDropDown("https://demowebshop.tricentis.com/desktops?orderby=5");
	}
	
	public void selectFourPerPage()
	{
		SelectHelper_Utility sh=new SelectHelper_Utility(displayPerPage);
		sh.selectOptionFromDropDownByText("4");
	}
	public void clickOnBuildYourOwnComputerAddToCart()
	{
		buildYourOwnComputerAddToCardButton.click();
	}
	public void performAddToCartForBuildYourOwnComputer()
	{
		SelectHelper_Utility shu=new SelectHelper_Utility(sortByDropdown);
		shu.selectOptionFromDropDown("https://demowebshop.tricentis.com/");
		SelectHelper_Utility shh=new SelectHelper_Utility(displayPerPage);
		shh.selectOptionFromDropDownByText("4");
		buildYourOwnComputerAddToCardButton.click();
	}
	
}
