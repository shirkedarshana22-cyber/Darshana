package Com.demowebshop.generic_Utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper_Utility
{
public Select sel;
//constructor
public SelectHelper_Utility(WebElement DropDownElement)
{
	this.sel=new Select(DropDownElement);
}
//Selection methods
public void selectOptionFromDropDown(int indexNo)
{
	sel.selectByIndex(indexNo);
}

public void selectOptionFromDropDown(String valueAttribute)
{
	sel.selectByValue(valueAttribute);
}
public void selectOptionFromDropDownByText(String visibleText)
{
	sel.selectByVisibleText(visibleText);
}
public void selectOptionFromDropDownByPartialText(String visibletext)
{
	sel.selectByContainsVisibleText(visibletext);
}
//DeSelection methods
public void deselectOptionFromDropDown(int indexNo)
{
	sel.selectByIndex(indexNo);
}

public void deselectOptionFromDropDown(String valueAttribute)
{
	sel.selectByValue(valueAttribute);
}
public void deselectOptionFromDropDownByText(String visibleText)
{
	sel.selectByVisibleText(visibleText);
}
public void deselectOptionFromDropDownByPartialText(String visibletext)
{
	sel.selectByContainsVisibleText(visibletext);
}
public void deselectAllOption()
{
	sel.deselectAll();
}
//fetch all the options
public void fetchAllOptionsinDropdown()
{
	List<WebElement> options = sel.getOptions();
	for(WebElement we:options)
	{
		System.err.println(we.getText());
	}
}
public void fetchAllselectedOptiosidropdow()
{
	List<WebElement> options = sel.getAllSelectedOptions();
	for(WebElement we:options)
	{
		System.err.println(we.getText());
	}
}
}
