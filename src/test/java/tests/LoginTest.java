package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

//import com.microsoft.playwright.*;
//import com.microsoft.playwright.options.*;

import base.BaseTest;
//import java.util.*;

public class LoginTest extends BaseTest {

	@Test
	public void test() {

		
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		//page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Performance")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).fill("test");
		page.getByText("-- Select --").first().click();
		page.getByText("Chief Executive Officer").click();
		page.getByText("-- Select --").first().click();
		page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Administration")).click();
		page.getByText("Current Employees Only").click();
		page.getByText("Current and Past Employees").click();
		page.getByText("-- Select --").click();
		page.getByText("Activated").click();
		page.locator(".oxd-icon.bi-calendar").first().click();
		page.getByText("15").click();
		page.locator(
				"div:nth-child(7) > .oxd-input-group > div:nth-child(2) > .oxd-date-wrapper > .oxd-date-input > .oxd-icon")
				.click();
		page.getByText("31").click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).fill("test123");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
		page.getByText("Invalid").click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard")).click();
		page.locator("canvas").nth(2).click(new Locator.ClickOptions().setPosition(190, 29));
		page.locator("canvas").nth(2).click(new Locator.ClickOptions().setPosition(206, 84));
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Directory")).click();
		page.locator("div:nth-child(7) > .oxd-sheet > .orangehrm-profile-picture > .orangehrm-profile-picture-img")
				.click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();
		assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin"))).isVisible();
	}
}
