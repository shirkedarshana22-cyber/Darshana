package Com.demowebshop.generic_Utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility
{
		// TO switch the driver control to the child or tab
		public void switchToChildWindowOrTab(WebDriver driver, String childWindowUrl)
		{
			Set<String> allIds = driver.getWindowHandles();
			for(String windowId:allIds)
			{
				driver.switchTo().window(windowId);
				if(driver.getCurrentUrl().contains(childWindowUrl))
				{
					break;
				}
			}
		}
		public void switchToChildWindowOrTab(String pageTitle, WebDriver driver)
		{
			Set<String> allIds = driver.getWindowHandles();
			for(String windowId:allIds)
			{
				driver.switchTo().window(windowId);
				if(driver.getCurrentUrl().contains(pageTitle))
				{
					break;
				}
			}

		}
//to launch and switch the control to new tab window
		public void launchNewWindow1(WebDriver driver)
		{
			driver.switchTo().newWindow(WindowType.WINDOW);
		}
		//to launch and switch the control to new tab window
		public void launchNewWindow(WebDriver driver)
		{
			driver.switchTo().newWindow(WindowType.TAB);
		}
		
		//Manage the browser window
		
		public void maximizeBrowser(WebDriver driver)
		{
			driver.manage().window().maximize();
		}
		//minimize
		public void minimizeBrowser(WebDriver driver)
		{
			driver.manage().window().minimize();
		}
		//full-screen
		public void launchBrowserInFullscreen(WebDriver driver)
		{
		driver.manage().window().fullscreen();
		}
		public Dimension fetchBrowserDimension(WebDriver driver)
		{
			return driver.manage().window().getSize();
		}
		//getsize
		public void setBrowserDimension(WebDriver driver, int width, int height)
		{
			driver.manage().window().setSize(new Dimension(width, height));
		} 
		//getposition
		public Point fetchBrowserCoordinate(WebDriver driver)
		{
			return driver.manage().window().getPosition();
					
		}
		//setPosition
		public void setBrowserCoordinates(WebDriver driver,int x, int y)
		{
			driver.manage().window().setPosition(new Point(x,y));
		}
		//implicit wait
		public void addGlobalWaitToPage(WebDriver driver, long seconds)
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}
		//explicit wait
		public void waitForTheElementToBeVisible(WebDriver driver, long seconds, WebElement element)
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		
		public void waitForTheElementToBeClickable(WebDriver driver, long seconds, WebElement element)
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		//alert
		public void acceptJavascriptPopup(WebDriver driver)
		{
			driver.switchTo().alert().accept();
		}
		public void dismissJavascriptPopup(WebDriver driver) 
		{
		driver.switchTo().alert().accept();	
		}
		public void addTextAndAcceptJavascriptPopup(WebDriver driver, String inputtext) 
		{
		Alert alert=driver.switchTo().alert();
		alert.sendKeys(inputtext);
		alert.accept();
		}
		
		public void addTextAndDismissJavascriptPopup(WebDriver driver, String inputtext) 
		{
		Alert alert=driver.switchTo().alert();
		alert.sendKeys(inputtext);
		alert.dismiss();
		}
		public String fetchJavascriptPopupMessage(WebDriver driver)
		{
		return driver.switchTo().alert().getText();
		}
		//Frames
		public void switchTheControlToFrameByIndex(WebDriver driver, int frameIndex)
		{
			driver.switchTo().frame(frameIndex);
		}
		public void switchTheControlToFrameByAttribute(WebDriver driver, String nameorID)
		{
			driver.switchTo().frame(nameorID);
		}
		public void switchTheControlToFrameByLocatedWebElement(WebDriver driver, WebElement element)
		{
			driver.switchTo().frame(element);
		}
		public void switchTheControlBackToParentFrame(WebDriver driver)
		{
			driver.switchTo().parentFrame();
		}
		public void switchTheControlToMainPage(WebDriver driver)
		{
			driver.switchTo().defaultContent();
		}
		//Navigation
		public void navigateToWebPage(WebDriver driver,String url)
		{
			driver.navigate().to(url);
		}
		public void navigateForwardToWebPage(WebDriver driver)
		{
			driver.navigate().forward();
		}
		public void navigateBackwardToWebPage(WebDriver driver)
		{
			driver.navigate().back();
		}
		public void refreshToWebPage(WebDriver driver)
		{
			driver.navigate().refresh();
		}
		//get
		public void openWebPage(WebDriver driver,String url)
		{
			driver.get(url);
		}
		//getTitle
		public String fetchTitleOfCurrentPage(WebDriver driver)
		{
			return driver.getTitle();
		}
		//getCurrentUrl
		public String fetchUrlOfCurrentPage(WebDriver driver)
		{
			return driver.getCurrentUrl();
		}
		//close
		public void closeTheCurrentBrowserWindow(WebDriver driver)
		{
			driver.close();
		}
		//quit
		public void quitFromTheBrowser(WebDriver driver)
		{
			driver.quit();
		}
	}
