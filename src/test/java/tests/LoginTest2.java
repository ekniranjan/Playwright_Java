package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

//import com.microsoft.playwright.*;
//import com.microsoft.playwright.options.*;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
//import java.util.*;

public class LoginTest2 extends BaseTest {

	@Test
	public void loginTest1() {

		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to Log in page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Adding user name");
		
		loginpage.addUserName("Admin");
		test.info("Adding password");
		loginpage.addPassword("admin123");
		test.info("Clicking login button");
		loginpage.clickLoginButton();
		test.info("We are on hompage");

		homepage.clickTimeLink();

		//ctrl+shift+f (eclipse correct format)
		// loginpage.login("Admin", "admin123");

	}
	
	@Test
	public void loginTest2() {

		test.skip("Skipping this testtt");
		throw new SkipException("Skipping this test");
		
	}
	@Test
	public void loginTest3() {

		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to Log in page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Adding user name");
		
		loginpage.addUserName("Admin");
		test.info("Adding password");
		loginpage.addPassword("admin123");
		test.info("Clicking login button");
		loginpage.clickLoginButton();
		test.info("We are on hompage");

		//homepage.clickTimeLink();

		//ctrl+shift+f (eclipse correct format)
		// loginpage.login("Admin", "admin123");

	}
}
