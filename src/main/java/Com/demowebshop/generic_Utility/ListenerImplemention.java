package Com.demowebshop.generic_Utility;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerImplemention extends Base_Class implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) 
    {
        Reporter.log("Executing on test start", true);
    }
    @Override
    public void onTestSuccess(ITestResult result) 
    {
        Reporter.log("Executing on test success", true);
    }
    @Override
    public void onTestFailure(ITestResult result) 
    {
        Reporter.log("Executing on test Failure", true);
        ScreenshotUtility su=new ScreenshotUtility();
        try {
        	su.takeScreenShotOfPage(driver);
        }catch(IOException e)
        {
        	e.printStackTrace();
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) 
    {
        Reporter.log("Executing on test Skipped", true);
    }
    
    @Override
    public void onStart(ITestContext result) 
    {
        Reporter.log("Executing on test start", true);
    }
    @Override
    public void onFinish(ITestContext result) 
    {
        Reporter.log("Executing on finish", true);
    }
    
}

