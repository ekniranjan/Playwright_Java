package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	// void means if it return any value (int, string...)
	public void setUp(Method method) {
		
		//Reprting
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
		
		// we are setting up the page and browser here
//Playwright
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		//default wait time is 3 secs(3000)
		//page.setDefaultTimeout(4000);
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		
		//Reporting logic
		// ITestResult this is coming from TestNG
		
		if(result.getStatus() == ITestResult.FAILURE) {
			
			test.fail(result.getThrowable()); //it will give the error or exception
		
			//Screenshot for fail
			
		String screenshotPath = ScreenshotUtil.takeScreenshotFail(page, result.getName());
		
		System.out.println("***Screenshot path :"+screenshotPath);
		String projectPath=System.getProperty("user.dir"); //this will give the project path
		String absoluteScreenshotPath = projectPath+"/"+screenshotPath;
		System.out.println("**** absoluteScreenshotPath :"+absoluteScreenshotPath);

		//test.addScreenCaptureFromBase64String(absoluteScreenshotPath); //this will add screenshot to the path
		test.addScreenCaptureFromBase64String(absoluteScreenshotPath, "screenshot");
		test.addScreenCaptureFromPath(absoluteScreenshotPath, "screenshot");//this will add screenshot to the path
		}else if(result.getStatus() == ITestResult.SUCCESS) {
			
			//Screenshot for Pass
			String screenshotPath = ScreenshotUtil.takeScreenshotPass(page, result.getName());
			
			System.out.println("***Screenshot path :"+screenshotPath);
			String projectPath=System.getProperty("user.dir"); //this will give the project path
			String absoluteScreenshotPath = projectPath+"/"+screenshotPath;
			System.out.println("**** absoluteScreenshotPath :"+absoluteScreenshotPath);

			//test.addScreenCaptureFromBase64String(absoluteScreenshotPath); //this will add screenshot to the path
			test.addScreenCaptureFromBase64String(absoluteScreenshotPath, "screenshot");
			test.addScreenCaptureFromPath(absoluteScreenshotPath, "screenshot");//this will add screenshot to the path
			test.pass("Test Passed");
		}else {
			test.skip("Test SKIPPED");
		}
		extent.flush();// this is to generate report

		// here we are closeing the browser and playwright
		//Browser cleanup
		if(browser!=null) browser.close();
		if(playwright!=null) playwright.close();
	}

}
