package DriverFactory;

import utilities.ConfigReader;

public class DriverTest {

	public static void main(String[] args) throws InterruptedException {
		
		DriverFactory.initDriver();
		DriverFactory.getDriver().get(ConfigReader.get("qaurl"));
		System.out.println("Title:" + DriverFactory.getDriver().getTitle());
		Thread.sleep(3000);
		DriverFactory.quitDriver();
	}

}
