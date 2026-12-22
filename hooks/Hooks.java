package hooks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import DriverFactory.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.ConfigReader;
import utilities.Constants;

 
public class Hooks {
	
	//Runs BEFORE every scenario
	
	@Before
	public void setUp(Scenario scenario) {
		DriverFactory.initDriver();
		DriverFactory.getDriver().get(ConfigReader.get("qaurl"));
		System.out.println("====START: " + scenario.getName() + "====");
		
	}
	
	//Runs AFTER every scenario
	@After
	public void tearDown(Scenario scenario) {
		WebDriver driver=DriverFactory.getDriver();
		
		if(scenario.isFailed() && driver != null) {
			byte[] screenshot=((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			
			//1.Attach to Cucumber + Allure report
			scenario.attach(screenshot,"image/png", scenario.getName());
			
			//2. Save as a file in target/screenshot/
			saveScreenshot(screenshot, scenario.getName());
		}
		
		System.out.println("===END: " +scenario.getName() +"->" + scenario.getStatus()+ "===");
		DriverFactory.quitDriver();
		}
	
	public void saveScreenshot(byte[] screenshot, String scenarioName) {
		try {
			String time= new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String filename= scenarioName.replace("[^a-zA-Z0-9]","-") + "-" +time + ".png";
			Path folder = Paths.get(Constants.SCREENSHOT_PATH);
			Files.createDirectories(folder);
			Files.write(folder.resolve(filename), screenshot);
		}catch (IOException e) {
			System.out.println("Screenshot not saved:" + e.getMessage());
			
		
		}
		
	}	
}
