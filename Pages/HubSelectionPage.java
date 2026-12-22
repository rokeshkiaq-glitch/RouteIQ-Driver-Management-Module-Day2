package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class HubSelectionPage {
	
	
	private WebDriver driver;
	private Elementutils utils;
	
	//Locators
	private By pageHeading=By.xpath("//*[contains(text(),'Select operational hub')]");
	private By launchButton=By.xpath("//button[contains(.,'Launch Operations Dashboard')]");
	
	//constructor
	public HubSelectionPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//pagecheck
	
	public boolean isHubPageDisplayed() {
		try {
			utils.waitForUrlContains("/auth/selecthub");
			return utils.isDisplayed(pageHeading);
		}catch(Exception e) {
			return false;
		}
	}
	
	//Actions
	public void selectHub(String hubName) {
		By huboption=By.xpath("//*[contains(text(),'" + hubName + "')]");
		utils.click(huboption);
	}
	
	public void clickLaunchDashboard() {
		utils.click(launchButton);
	}
	
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
	}

}
