package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class DashboardPage {

	private WebDriver driver;
	private Elementutils utils;
	

	//locators
	private By dashboardHeading=By.xpath("//*[contains(text(),'Operations dashboard')]");
	private By OnboardingTab=By.xpath("//span[text()='Onbording']");
	
	
	//Constructor
	public DashboardPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//page check
	
	public boolean isDashboardDisplayed() {
		try {
			utils.waitForUrlContains("/app/dashboard");
			return utils.isDisplayed(dashboardHeading);
		}catch(Exception e) {
			return false;
		}
	}
	
	//selected hub shown in the top dropdown
	public boolean isSelectedHubDisplayed(String hubName) {
		By selectedHub=By.xpath("(//*[contains(text(),'" +hubName + "')])[1]");
		return utils.isDisplayed(selectedHub);
	}
	
	//logged in username at top right
	public boolean isUserNameDisplayed(String userName) {
		By userNameText=By.xpath("(//*[contains(text(),'" +userName + "')])[1]");
		return utils.isDisplayed(userNameText);
	}
	
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
	}
	
	
}
