package com.testingproject.TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import resources.ExtentReporterNG;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener {

    ExtentReports extent= ExtentReporterNG.getReportObject();
    ExtentTest test;

    ThreadLocal<ExtentTest> threadLocal=new ThreadLocal<ExtentTest>();


    public void onTestStart(ITestResult result){
        test=extent.createTest(result.getMethod().getMethodName());
        threadLocal.set(test); //Unique thread id assigned
    }

    public void onTestSuccess(ITestResult result){
        threadLocal.get().log(Status.PASS,"Test Pass");
    }

    public void onTestFailure(ITestResult result){
        threadLocal.get().fail(result.getThrowable());
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e){
            e.printStackTrace();
        }
        String filePath;
        try {
            filePath=getScreenShot(result.getMethod().getMethodName(),driver);
            threadLocal.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
        } catch (IOException e) {
           e.printStackTrace();
        }

    }

    public void onFinish(ITestContext context){
        extent.flush();
    }

}
