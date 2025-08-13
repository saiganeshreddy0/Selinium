package com.pandemic.cucumber.tests;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/com/pandemic/cucumber/features",
	    glue = {
	        "com.pandemic.cucumber.definations",
	        "com.pandemic.hooks",     
	        "com.pandemic.cucumber.setup",
	    },
	    plugin = {"pretty", "html:target/cucumber-report.html"},
	    monochrome = true,
	    tags="@District or @Virus"
	)

public class CucumberRunnerTests extends AbstractTestNGCucumberTests {
}