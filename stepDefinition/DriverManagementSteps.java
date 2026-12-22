package stepDefinition;

import org.testng.Assert;


import DriverFactory.DriverFactory;
import Pages.DriverManagementPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class DriverManagementSteps {
	private DriverManagementPage driverPage;
	
	// page
	
	@when("user opens the Driver Management page")
	public void user_opens_the_driver_management_page() {
		driverPage = new DriverManagementPage(DriverFactory.getDriver());
		driverPage.clickDriverManagement();
		}
	
	@Then("drivers page should be displayed")
	public void drivers_page_should_be_displayed() {
		Assert.assertTrue(driverPage.isDriverPageDisplayed(), "Drivers page is not displayed");
	}
	
	// Export
	@When("user clicks the Export CSV button")
	public void user_clicks_the_export_csv_button() {
		driverPage.clickExportCsv();
	}
	
	@Then("a CSV file should be downloaded")
	public void a_csv_file_should_be_downloaded() {
		Assert.assertTrue(driverPage.isCsvDownloaded(), "CSV file is not downloaded");
	}
	
	// Import
	@When("user imports the drivers CSV file{string}")
	public void user_imports_the_drivers_csv_file(string filepath) {
		driverpage.importCsv(filePath);
	}
	
	
	@Then("import success message {string} should be shown")
	public void import_success_message_should_be_shown(String message) {
		Assert.assertTrue(driverPage.isTextShown(message), "Message not shown" + message);
	}
	
	
	//Add driver
	@when("user clicks the Add Driver button")
	public void user_clicks_the_add_driver_button() {
		driverPage.clickAddDriver();
		
	}
	@Then("add driver form should be displayed")
	public void add_driver_form_should_be_displayed() {
		Assert.assetTrue(driverPage.isAddDriverFormDisplayed(), "Add driver form is not displayed");
	}
	
	@when("user enters vaild driver details")
	public void user_enters_vaild_driver_details() {
		fillForm("","");
	}
	
	@when("user enters driver details with {string} as {string}")
	public void  user_enters_vaild_driver_details_with(String field, String value) {
		fillForm(field, value);
	}
	
	// fill every field with vaild data and changes only given field
	private void fillForm(String field, Strig vale) {
		String time = String.valueOf(System.valueOf(System.currentTimemillis());
		
		
		String name = "Auto Driver";
		String mobile = "9" + time.substring(4);
		String emergency = "8" + time.substring(4);
		String dob = "15-08-1995";
		String aadhaar = "2" + time.substring(2);
		String licence = "TN012020" + time.substring(2);
		String expiry = "31-12-2032";
		String terminal = "Bhiwandi central hub (BH-001)";
		String coridor = "Mumbai";
		String shift = "Morning Shift";
		
		
		swith(field) {
			case "":           break;
			case "name":      name = value;    break;
			case "mobile":     mobile = value;  break;
			case "emergency": emergency = value; break;
			case "dob"  : dob = value; break;
			case "aadhaar":   aadhaar = value; break;
			case "licence": licence = value; break;
			case "expiry": expiry = value; break;
			case "terminal": terminal = value; break;
			case "corridor": corridor = value; break;
			case "shift": shift = value; break;
			
			default:
				Assert.fail("Unknown field: " + field);
			
		
		}
		
		
		driverPage.entername(name);
		driverPage.enterMobile(mobile);
		driverPage.enterEmergrncyMobile(emergency);
		driverPage.enterDateOfBirth(dob);
		driverPage.enterAadhaar(aadhaar);
		driverPage.enterLicenceNumber(licence);
		driverPage.enterLicenceExpiry(expiry);
		driverPage.enterLicenceClass();
		driverPage.uploadDocument();
		driverPage.selectTerminal(terminal);
		driverPage.selectCorridor(corridor);
		driverPage.selectShift(shift);
		
		
		
	}
	
	
	@And("user clicks the submit driver button")
	public void user_clicks_the_submot_driver_button() {
		driverPage.clickSubmit();
		
	}
	
	@Then(:driver form message {string should be shown")"
    public void driver_form_message_should_be_shown(String expected) {
		Asser.asserEquals(driverPage.getFormMessage(), expected);
	}
	
	@Then("driver should not be added")
	public void driver_should_not_be_added() {
		Assert.assertTrue(driverPage.isDrivernotAdded(), "Driver was added with invaild data");
	}
	
	
	@when("user clicks the cancel driver button")
	public void user_clicks_the_cancel_driver_button() {
		driverpage.clickCancel();
		
	}
	
	@Then("add driver form should be closed")
	public void add_driver_form_should_be_closed() {
		Assert.assertTrue(driverPage.isAddDriverFormClosed(), "Add driver form is still open");
	}
}
	



