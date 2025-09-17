package com.testingproject.TestComponents;

import com.testingproject.pageObjects.LandingPage;
import io.qameta.allure.internal.shadowed.jackson.core.type.TypeReference;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public LandingPage landingPage;
    public WebDriver initializeDriver() throws IOException {

        Properties prop=new Properties();
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//GlobalData.properties");
        prop.load(file);
        String browserName=System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
        //String browserName=prop.getProperty("browser");

        if(browserName.equalsIgnoreCase("chrome")) {
            ChromeOptions options=new ChromeOptions();
            if(browserName.contains("headless")) {
                options.addArguments("headless");
            }
             driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));
        }

        else if(browserName.equalsIgnoreCase("firefox")){
             driver = new FirefoxDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
             driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    @BeforeMethod (alwaysRun = true)
    public LandingPage launchApp() throws IOException {
        driver=initializeDriver();
         landingPage=new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException {
        //Convert json to String
        String jsonContent= FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

        //Convert String to HashMap --Jackson databind
        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });

        return data;
    }

    public String getScreenShot(String testCaseName,WebDriver driver) throws IOException {
        TakesScreenshot ts=(TakesScreenshot) driver;
        File source= ts.getScreenshotAs(OutputType.FILE);
        File target=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
        FileUtils.copyFile(source,target);
        return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown(){
        driver.quit();
    }
}
