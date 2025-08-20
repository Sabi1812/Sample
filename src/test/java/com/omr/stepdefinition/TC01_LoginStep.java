package com.omr.stepdefinition;

import org.junit.Assert;

import com.omr.baseClass.BaseClass;
import com.omr.pages.LoginPage;
import com.omr.pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC01_LoginStep extends BaseClass
{
	

	@Given("User is on the Home page")
	public void user_is_on_the_home_page() 
	{
		browserLaunch("googleChrome");
		launchtheappln("https://adactinhotelapp.com/");
		maximizewindow();
		implicitWait();
	}
	@When("User enter username {string} and password {string}")
	public void user_enter_username_and_password(String username, String password) 
	{
		LoginPage loginPage = new LoginPage();
		loginPage.enterCredentials(username, password);
	}
	@When("User click login button")
	public void user_click_login_button()
	{
		LoginPage loginPage = new LoginPage();
		loginPage.clickLogin();
	}
	@Then("User verify the success message after login {string}")
	public void user_verify_the_success_message_after_login(String expectedWelcomeMessage)
	{
		SearchPage page = new SearchPage();
		String actualWelcomeMessage = page.actualWelcomeMessage();
		Assert.assertEquals("verify the message after Login", expectedWelcomeMessage,actualWelcomeMessage);
	}
	


	@Then("User verify the error message after clicking the login {string}")
	public void user_verify_the_error_message_after_clicking_the_login(String expectedErrorMessage) 
	{
	   LoginPage loginPage = new LoginPage();
	   String actualErrorMessage = loginPage.actualErrorMessage();
	   Assert.assertTrue("verify the error message after failure login", actualErrorMessage.contains(expectedErrorMessage));
	  
	}





}
