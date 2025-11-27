package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {

	
	//to run suite cmd-->mvn clean test -DsuiteXmlFile=testng.xml
	//below is the command to run plawright locator tool
	//Run Codegen from CLI-
	//mvn exec:java -P run-cli -Dexec.args="codegen https://opensource-demo.orangehrmlive.com"
	//we can run using testng.xml --> mvn clean test -DsuiteXmlFile=testng.xml
	//we can run our test in cmd using (in cmd directory should be on project)--> mvn clean test
	//POM(Page Object Model) is a design patter used in Automation
	//It helps you write clean, reusable and maintable test code.
	
	@Test
	public void verifyTitle() {
		page.navigate("https://google.com/ncr");
		// Handle cookie popup
		if (page.isVisible("button:has-text('Accept all')")) {

			page.click("button:has-text('Accept all')");
		}

		System.out.println(" Title of the page  ===" + page.title());

	}

//	public static void main(String[] args) {
//		
//		 try (Playwright playwright = Playwright.create()) {
//	            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//	            Page page = browser.newPage();
//	            page.navigate("https://playwright.dev");
//	            System.out.println(" Title of the page  ==="+page.title());
//	        }
//		
//	}
//
//}
}
