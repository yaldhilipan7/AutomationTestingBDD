package com.Runner_Class;

import org.junit.runner.RunWith;

import com.baseclass.Base_Class;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
 
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "C:\\Users\\Admin\\eclipse-workspace\\AutomationTestingBDD\\src\\test\\java\\com\\FeatureFile\\Feature.feature",
    glue = "com.Step_Definition",
 
    dryRun = false,
 
   //tags = "@Login",
 
    plugin = {
 
    "pretty",
 
    "html:target/CucumberReport.html",
 
    "json:target/Cucumber.json",
 
    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
 
    },
 
    monochrome = true
 
    )

public class Runner_Class extends Base_Class {

	@BeforeClass

	public static void Startup() {
		browserLaunch();
		maximize();
	}

	@AfterClass
	public static void end() {
		driver.quit();
	}

}
