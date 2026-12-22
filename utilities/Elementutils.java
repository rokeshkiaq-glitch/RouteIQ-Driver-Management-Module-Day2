package utilities;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Elementutils {

	private WebDriver driver;
	private WebDriverWait wait;

	public Elementutils(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
	}
	
	
	//waits
	
	public WebElement waitForVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
		
	}
	
	public WebElement waitForPresence(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));	
	}
	
	public boolean waitForInvisibility(By locator) {
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
		
	}

	public boolean waitForText(By locator,String text) {
		return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
		
	}

	public boolean waitForUrlContains(String urlPart) {
		return wait.until(ExpectedConditions.urlContains(urlPart));
	}

	//Actions
	
	public void click(By locator) {
		waitForClickable(locator).click();
	}
	
	public void type(By locator ,String text) {
		WebElement element=waitForVisible(locator);
		element.clear();
		element.sendKeys(text);
	}
	
	public String getText(By locator) {
		return waitForVisible(locator).getText();
		
	}
	
	public boolean isTextDisplayed(String text) {
		By textLocator=By.xpath("//*[contains(text(),'" + text +"')]");
		return isDisplayed(textLocator);
	}
	
	
	public boolean isDisplayed(By locator) {
		try {
			return waitForVisible(locator).isDisplayed();
		}
		catch(Exception e) {
			return false;
		}
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}