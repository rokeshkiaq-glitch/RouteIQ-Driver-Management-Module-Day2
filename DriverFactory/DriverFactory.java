package DriverFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;
import utilities.Constants;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	//1.open the browser
	public static void initDriver() {
		String browser= ConfigReader.get("browser");
		
		switch(browser) {
		
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver(getChromeOptions()));
			break;
		
	    case "firefox":
		    WebDriverManager.firefoxdriver().setup();
		    driver.set(new FirefoxDriver());
		    break;
		    
	    case "edge":
		    WebDriverManager.edgedriver().setup();
		    driver.set(new EdgeDriver());
		    break;
		    
		default:
			throw new RuntimeException("Invalid broswer in config.properties:" +browser);
			
		}
		
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Constants.PAGE_LOAD_TIMEOUT));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Constants.IMPLICIT_WAIT));
		
		
	}
	
	//2.Chrome settings-stop password popups
	private static ChromeOptions getChromeOptions() {
		ChromeOptions options=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("credentials_enable_service",false);
		prefs.put("profile.password_manager_enabled",false);
		prefs.put("profile.password_manager_leak_detection",false);
		options.setExperimentalOption("prefs", prefs);
		options.addArguments("--disable-notifications");
		return options;
	}
	
	
	//3.Give the current thread's browser
	public static WebDriver getDriver() {
		return driver.get();
	
	}
	
	//4.close the browser
	public static void quitDriver() {
		if (getDriver() !=null) {
			getDriver().quit();
			driver.remove();
			
		}
	}
}
