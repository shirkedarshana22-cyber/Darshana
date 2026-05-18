package Com.demowebshop.generic_Utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	Java_Utility ju=new Java_Utility();
	public void takeScreenShotOfPage(WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File target=new File("./FailureScreenshot/failed_demowebshop_ss"+ju.getTimeStamp()+".png");
		FileHandler.copy(src, target);
	}
	public void takeScreenShotOfWebElement(WebElement targetElement) throws IOException
	{
		File src = targetElement.getScreenshotAs(OutputType.FILE);
		File target=new File("./FailureScreenshot/failed_demowebshop_ss"+ju.getTimeStamp()+".png");
		FileHandler.copy(src, target);
	}
}
