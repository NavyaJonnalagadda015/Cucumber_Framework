package com.cucumberFramework.stepdefinitions;

import com.cucumberFramework.helper.LocalProfileHelper;
import com.cucumberFramework.helper.OperationLogger;
import com.cucumberFramework.helper.WaitHelper;
import com.cucumberFramework.pageObjects.LocalAuthPage;
import com.cucumberFramework.testBase.TestBase;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LocalAuthStepDefinitions {

	private LocalAuthPage authPage;
	private WaitHelper waitHelper;

	private LocalAuthPage getAuthPage() {
		if (authPage == null) authPage = new LocalAuthPage(TestBase.driver);
		return authPage;
	}

	private WaitHelper getWaitHelper() {
		if (waitHelper == null) waitHelper = new WaitHelper(TestBase.driver);
		return waitHelper;
	}

	@Given("^I am on the local login page$")
	public void i_am_on_the_local_login_page() throws Throwable {
		OperationLogger.logStep("Navigate to login page");
		String baseUrl = LocalProfileHelper.getLocalWebBaseUrl();
		TestBase.driver.get(baseUrl + "login.html");
		getWaitHelper().WaitForElement(getAuthPage().usernameInput, 10);
	}

	@When("^I login using the default local profile$")
	public void i_login_using_the_default_local_profile() throws Throwable {
		OperationLogger.logStep("Login with default profile");
		String user = LocalProfileHelper.getDefaultUsername();
		String pass = LocalProfileHelper.getDefaultPassword();
		getAuthPage().enterUsername(user);
		getAuthPage().enterPassword(pass);
		OperationLogger.logStep("Submit login form");
		getAuthPage().clickLogin();
	}

	@When("^I login with username \"([^\"]*)\" and password \"([^\"]*)\" from local profiles$")
	public void i_login_with_username_and_password_from_local_profiles(String username, String password) throws Throwable {
		OperationLogger.logStep("Login", "username=" + (username.isEmpty() ? "(empty)" : username));
		getAuthPage().enterUsername(username);
		getAuthPage().enterPassword(password);
		OperationLogger.logStep("Submit login form");
		getAuthPage().clickLogin();
	}

	@Then("^I should be on the dashboard and see I am logged in$")
	public void i_should_be_on_the_dashboard_and_see_i_am_logged_in() throws Throwable {
		OperationLogger.logStep("Verify dashboard - user logged in");
		getWaitHelper().WaitForElement(getAuthPage().logoutButton, 10);
		getAuthPage().logoutButton.isDisplayed();
	}

	@And("^I sign out from the dashboard$")
	public void i_sign_out_from_the_dashboard() throws Throwable {
		OperationLogger.logStep("Sign out from dashboard");
		getAuthPage().clickLogout();
	}

	@Then("^I should be back on the local login page$")
	public void i_should_be_back_on_the_local_login_page() throws Throwable {
		OperationLogger.logStep("Verify back on login page");
		getWaitHelper().WaitForElement(getAuthPage().usernameInput, 10);
		getAuthPage().usernameInput.isDisplayed();
	}

	@When("^I go to the signup page$")
	public void i_go_to_the_signup_page() throws Throwable {
		OperationLogger.logStep("Navigate to signup page");
		getAuthPage().clickSignupLink();
		getWaitHelper().WaitForElement(getAuthPage().signupUsernameInput, 10);
	}

	@When("^I create an account using the signup local profile$")
	public void i_create_an_account_using_the_signup_local_profile() throws Throwable {
		OperationLogger.logStep("Create account", "using signup profile");
		getAuthPage().enterSignupUsername(LocalProfileHelper.getSignupUsername());
		getAuthPage().enterSignupEmail(LocalProfileHelper.getSignupEmail());
		getAuthPage().enterSignupPassword(LocalProfileHelper.getSignupPassword());
		getAuthPage().enterSignupConfirm(LocalProfileHelper.getSignupPassword());
		OperationLogger.logStep("Submit signup form");
		getAuthPage().clickSignupButton();
	}

	@Then("^I should be redirected to the login page$")
	public void i_should_be_redirected_to_the_login_page() throws Throwable {
		OperationLogger.logStep("Verify redirected to login after signup");
		Thread.sleep(1500);
		getWaitHelper().WaitForElement(getAuthPage().usernameInput, 10);
		getAuthPage().usernameInput.isDisplayed();
	}

	@When("^I login with invalid username \"([^\"]*)\" and wrong password \"([^\"]*)\"$")
	public void i_login_with_invalid_credentials(String username, String password) throws Throwable {
		OperationLogger.logStep("Attempt login with wrong credentials", "user=" + username);
		getAuthPage().enterUsername(username);
		getAuthPage().enterPassword(password);
		OperationLogger.logStep("Submit login (expect failure)");
		getAuthPage().clickLogin();
	}

	@Then("^I should see error message \"([^\"]*)\"$")
	public void i_should_see_error_message(String expectedText) throws Throwable {
		OperationLogger.logStep("Verify error message", expectedText);
		getWaitHelper().WaitForElement(getAuthPage().messageDiv, 5);
		String actual = getAuthPage().messageDiv.getText();
		if (!actual.contains(expectedText)) {
			throw new AssertionError("Expected error message to contain '" + expectedText + "' but got: " + actual);
		}
	}

	@Then("^I should remain on the login page$")
	public void i_should_remain_on_the_login_page() throws Throwable {
		OperationLogger.logStep("Verify still on login page");
		getWaitHelper().WaitForElement(getAuthPage().usernameInput, 5);
		getAuthPage().usernameInput.isDisplayed();
	}

	@When("^I go to delete account page$")
	public void i_go_to_delete_account_page() throws Throwable {
		OperationLogger.logStep("Navigate to delete account page");
		getAuthPage().clickDeleteAccountLink();
		getWaitHelper().WaitForElement(getAuthPage().deleteConfirmButton, 10);
	}

	@When("^I confirm account deletion$")
	public void i_confirm_account_deletion() throws Throwable {
		OperationLogger.logStep("Confirm account deletion");
		getAuthPage().clickDeleteConfirm();
	}

	@Then("^I should see account deleted and redirected to login$")
	public void i_should_see_account_deleted_and_redirected_to_login() throws Throwable {
		OperationLogger.logStep("Verify account deleted, redirected to login");
		Thread.sleep(1200);
		getWaitHelper().WaitForElement(getAuthPage().usernameInput, 10);
		getAuthPage().usernameInput.isDisplayed();
	}

	@When("^I cancel account deletion$")
	public void i_cancel_account_deletion() throws Throwable {
		OperationLogger.logStep("Cancel account deletion");
		getAuthPage().clickDeleteCancel();
	}

	@Then("^I should be back on the dashboard$")
	public void i_should_be_back_on_the_dashboard() throws Throwable {
		OperationLogger.logStep("Verify back on dashboard");
		getWaitHelper().WaitForElement(getAuthPage().logoutButton, 10);
		getAuthPage().logoutButton.isDisplayed();
	}
}
