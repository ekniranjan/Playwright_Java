package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
	
	//Locators
	private Page page;
	//private final String usernameTextbox="getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Username\"))";
	//private final String passwordTextbox="getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Password\"))";
	//private final String loginButton="getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Login\"))";
	
	private final String usernameTextbox= "input[name='username']";
	private final String passwordTextbox="input[name='password']";
	private final String loginButton="button[type='submit']";
	
	//Constructor
	public LoginPage(Page page ) {

		this.page=page;
	}
	
	//Page Actions
	public void addUserName(String username) {
		page.fill(usernameTextbox, username);	
	}
	
	public void addPassword(String password) {
		page.fill(passwordTextbox, password);
	}
	
	public void clickLoginButton() {
		page.click(loginButton);
		
	}
	
	//above all atomic functions 
	
	//below is the single method for all actions
	
	public void login(String username, String password ) {
		
		page.fill(usernameTextbox, username);
		page.fill(passwordTextbox, password);
		page.click(loginButton);
		
	}

}
