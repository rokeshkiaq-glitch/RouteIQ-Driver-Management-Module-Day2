package testRunner;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features",
glue= { "stepDefinition","hooks" },
tags="@positive",
plugin = {"pretty" ,
		"html:target/cucumber-reports/cucumber.html",
		"json:target/cucumber-reports/cucumber.json",
		"io.qameta.allure.cucumber8jvm.AllureCucumber8Jvm",
		"rerun:target/failed_scenarios.txt"} ,
dryRun = false,
monochrome=true)

public class TestRunner extends AbstractTestNGCucumberTests{
	
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios(ITestContext context){
		return super.scenarios(context);
	}
	
	 
}
