package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class Loginpage {

	private WebDriver driver;
	private Elementutils utils;

	//locators
	private By pageTitle = By.xpath("//h1[text()='Sign in to RouteIQ']");
	private By orgCodeField=By.xpath("//input[@name='orgCode']");
	private By workEmailField = By.id("email");
	private By passwordField = By.id("password");
	private By signInButton= By.xpath("//button[text()='Sign in']");
	
	//constructor
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//page check
	public boolean isLoginPageDisplayed() {
		return utils.isDisplayed(pageTitle);
	}
	
	
	//Actions
	public void enterOrgCode(String orgCode) {
		utils.type(orgCodeField, orgCode);
	}
	
	public void enterWorkEmail(String email) {
		utils.type(workEmailField, email);
	}
	
	public void enterPassword(String password) {
		utils.type(passwordField, password);
	}
	
	public void clickSignIn() {
		utils.click(signInButton);
	}
	
	public void clickOutside() {
		utils.click(pageTitle);

	}
	
	//All 3 fields + Sign in one call
	public void login(String orgCode, String email, String password) {
		enterOrgCode(orgCode);
		enterWorkEmail(email);
		enterPassword(password);
		clickSignIn();
		
	}
	
	//validations
	public boolean isErrorMessageDisplayed(String errorText) {
		return utils.isTextDisplayed(errorText);
	}
	
	public String getBrowserMessage() {
		By[] fields= {orgCodeField , workEmailField, passwordField };
		 
		for(By field : fields) {
			String msg=utils.waitForPresence(field).getDomProperty("validationMessage");
			if(msg != null && !msg.isEmpty()) {
				return msg;
			}
			
		}
		
		return "";
		

	}
	
	
	
	//public boolean isForgotPasswordDisplayed() {
	//	return utils.isDisplayed(forgotPasswordLink);
	
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
		
	}
}
