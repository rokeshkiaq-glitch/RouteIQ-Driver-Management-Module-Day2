package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import DriverFactory.DriverFactory;
import Pages.DashboardPage;
import Pages.HubSelectionPage;
import Pages.Loginpage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class LoginSteps {
	
	private Loginpage loginPage;
	private HubSelectionPage hubPage;
	private DashboardPage dashboardPage;
	
	//Background

	@Given("user is on the RouteIQ login page")
	public void user_is_on_the_route_iq_login_page() {
		loginPage=new Loginpage(DriverFactory.getDriver());
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login Page is not displayed");
		
	}
	
	//Positive flow
	@When("user enters valid organization code, work email and password")
	public void user_enters_valid_organizationcode_workemail_and_password() {
		loginPage.enterOrgCode(ConfigReader.get("APP_ORGANIZATION_CODE")); //MAH-LOGIX
		loginPage.enterWorkEmail(ConfigReader.get("APP_WORK_EMAIL"));    //testingteamkiaq@gmail.com
		loginPage.enterPassword(ConfigReader.get("APP_PASSWORD"));	    //Testing@123456
	}
	
	//Negative scenario
	
	@When("user enters organization code {string}, work email {string} and password {string}")
		public void user_enters_login_details(String orgCode,String email, String password) {
			loginPage.enterOrgCode(orgCode);
			loginPage.enterWorkEmail(email);
			loginPage.enterPassword(password);
		}
	
	@And("user clicks the Sign-in button")
	public void user_clicks_on_sign_in_button() {
		loginPage.clickSignIn();
	}
	
	@When("user clicks outside the field")
	public void user_clicks_outside_the_field() {
		loginPage.clickOutside();
	}
	
	
	
	@Then("hub selection page should be displayed")
	public void hub_selection_page_should_be_displayed() {
		hubPage=new HubSelectionPage(DriverFactory.getDriver());
		Assert.assertTrue(hubPage.isHubPageDisplayed(),"Hub selection page is not displayed");
		
	}
	
	@When("user selects the hub {string}")
	public void user_selects_the_hub(String hubName) {
		hubPage.selectHub(hubName);
	}
	
	@And("user clicks on Launch Operations Dashboard button")
	public void user_clicks_on_launch_operations_dashboard_button() {
		hubPage.clickLaunchDashboard();
	}
	
	@Then("operations dashboard page should be displayed")
	public void operations_dashboard_page_should_be_displayed() {
		dashboardPage=new DashboardPage(DriverFactory.getDriver());
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Operations dashboard is not displayed");
		Assert.assertTrue(dashboardPage.getCurrentUrl().contains("/app/dashboard"),"URL is not /app/dashboard.Actual: " +dashboardPage.getCurrentUrl());
		
	}
	
	@And("selected hub {string} should be shown on the dashboard")
	public void selected_hub_should_be_shown_on_the_dashboard(String hubName) {
		Assert.assertTrue(dashboardPage.isSelectedHubDisplayed(hubName), "Selected hub not shown on dashboard: " + hubName);
	}

	
	
	
	@Then("{string} message should be shown")
	public void message_should_be_shown(String expected) {
		Assert.assertEquals(loginPage.getBrowserMessage(),expected);

	}
	
	@Then("{string} error should be shown")
	public void error_should_be_shown(String expected) {
		Assert.assertTrue(loginPage.isErrorMessageDisplayed(expected), "error not shown: " + expected);

	}
	
	
	
	
	
	
	

}
