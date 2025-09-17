package com.testingproject.Tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class ExtentReportsDemo {
    ExtentReports report;
    @BeforeTest
    public void reporter(){

        String path=System.getProperty("user.dir")+"\\reports\\index.html";
        ExtentSparkReporter reporter=new ExtentSparkReporter(path);
        reporter.config().setDocumentTitle("Test Results");
        reporter.config().setReportName("Automation Report");

        report=new ExtentReports();
        report.attachReporter(reporter);
        report.setSystemInfo("Tester","Poonam");

    }

    @Test
    public void initialDemo(){
        ExtentTest test=report.createTest("Initial Demo");
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/");
        System.out.println(driver.getTitle());
        report.flush();
        test.fail("Result don't match");

    }
}
