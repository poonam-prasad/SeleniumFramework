package com.testingproject.cucumber.Options;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "C:\\Users\\poonam.prasad\\IdeaProjects\\SeleniumAdvancedFramework\\src\\test\\java\\Features",
        glue={"stepDefinations"},
monochrome = true,plugin = {"json:target/jsonReports/cucumber-report.json"},tags="@Regression")

public class TestRunner extends AbstractTestNGCucumberTests {
}
