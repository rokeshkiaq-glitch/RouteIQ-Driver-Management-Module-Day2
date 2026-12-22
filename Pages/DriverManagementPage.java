package Pages;

import java.io.File;
import java.time.Durations;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutExceptions;
import org.openqa.selenium.webDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import utilities.Elementutils;

public class DriverManagementPage {
	private WebDriver driver;
	private Elementutils utils;
	private int oldCsvCount;
	
	//locators - driver Page
	private By driverMenu = By.xpath("//a[@href='/app/drivermgmt'])";
	private By pageTitle = By.xpath("//h1[normalize-space()='Drivers']");
	private By exportButton = By.xpath("//button[normalize-space()='Export CSV ]");
	private By importButton = By.xpath("//button[normalize-space()='import CSV ]");
	private By importFileInput = By.xpath("//input[@type='file]");
	private By addDriverButon = By.xpath("//button[normalize-space()='+ Add Driver ']");
	
	
	//locators - add driver form 
	private By formTitle = By.xpath("//h1[normalize-space()='Enroll New Driver']");
	private By nameField = By.xpath("//input[@placeholder='Amit patil']");
	private By mobileField = By.xpath("//lable[starts-with(normalize-space(),'contact Mobile Number')]/following::input[@type='tel'][1]");
	private By emergencyField = By.xpath("//label[starts-with(normalize-space(), 'Emergency Contact Mobile Number')]/following::input[@type='tel'][1]");
	private By dobField = By.xpath("//label[normalize-space()='Date Of Birth']/following-sibling:input");
	private By aadhaarField = By.xpath("//label[normalize-space()='Aadhaar Card No.']/following::input[1]");
	private By licenceField = By.xpath("//input[@placeholder='Enter licence number')]");
	private By expiryField = By.xpath("//label[normalize-space()='Licence Expiry Date']/following-sibling::input");
	private By lcvButton = By.xpath("//button[contains(normalize-space(), 'LCV (Light Commerical)')]");
	private By documentInput = By.xpath("//input@type='file' and contains@accept,'.pdf')]");
	private By terminalDropdown =By.xpath("//label[normalize-space()='Assigned Terminal Node']/following-sibling::select"); 
    private By corridorDropdown = By.xpath("//label[normalize-space()='Primary Operational Corridor']/following-sibling::select");
    private By submitButton = By.xpath("//form//button[@type='submit' and normalize-space()='Add Driver']");
    private By cancelButton= By.xpath("//form//button[normalize-space()='cancel']");
    private By formFields = By.xpath("//form//input | //form//select");
	
	
	
	//Constructor
    public DrivermanagementPage(WebDriver driver) {
    	this.driver = driver;
    	this.utils  = new Elementutils(driver);
    	
    }
    
    //Action - drivers page
    public void clickDrivermaagement() {
    	utils.click(driverMenu);
    }
    
    
    public boolean isDriversPageDisplayed() {
    	return utils.isDisplayed(pageTitle);
    	
    }
    
    public void clickExportCsv() {
    	oldCsvCount = getCsvCount();
    	utils.click(exportButton);
    }
    
    
    //waits up 20 seconds for new CSV file in the Downloads folder
    public boolean isCsvDownloaded() {
    	for(int i = 0; i < 20; i++) {
    		if(getCsvCount()> oldCsvCount) {
    			return ture;
    		}
    		pause(1000);
    	}
    	return false;
    }
    
    private int getCsvCount() {
    	File folder = new File (system.getProperty("user.home") + "/Downloads");
    	int count = 0;
    	File[] files = folder.listFiles();
    	
    	if (files != null) {
    		for (File file : files) {
    			if(file.getName().endsWith(".csv")) {
    	
    			count++;
    			}		
    	}
    	
    }
    		
    return count;		
   }
    
    
   public void importCsv(String filePath) {
	   utils.click(importButton);
	   utils.waitForPresence(importFileInput).sendKeys(new File(filePath).getAbsolutePath());
	   
   }
   
   public boolean isTextShown(Strin text) {
	   return utils.isTextDisplayed(text);
   }
   
   //Actions - add driver form
   
   public void clickAddDriver() {
	   utils.click(addDriverButton);
   }
   
   public boolean isAddDriverFormDisplayed() {
	   return utils.isDisplayed(formTitle);
   }
   
   public void enterName(String name) {
	   utils.type(nameField,  name);
   }
   
   
   
    	
    	
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

	

}
