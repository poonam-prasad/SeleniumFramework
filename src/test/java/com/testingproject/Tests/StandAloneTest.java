package com.testingproject.Tests;

import com.testingproject.pageObjects.LandingPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class StandAloneTest {

    @Test
    public void testStandalone() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");

        LandingPage landingPage=new LandingPage(driver);
        landingPage.loginApplication("TestingSonam@gmail.com","Test@123");

        Thread.sleep(5000);
       List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));

        WebElement reqPdt=products.stream().filter(product ->
                product.findElement(By.cssSelector("b")).getText().equals("ADIDAS ORIGINAL")).findFirst().orElse(null);

        reqPdt.findElement(By.cssSelector(".card-body button:last-of-type")).click();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));


        WebDriverWait wait1=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[routerlink*='cart']")));

        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        Thread.sleep(5000);

        List<WebElement> productName=driver.findElements(By.cssSelector(".cartSection h3"));
       boolean match= productName.stream().anyMatch(pdtName -> pdtName.getText().equalsIgnoreCase("ADIDAS ORIGINAL"));
       Thread.sleep(2000);
        Assert.assertTrue(match);

        driver.findElement(By.xpath("//button[text()='Checkout']")).click();
        Thread.sleep(2000);

        Actions action=new Actions(driver);
        action.sendKeys(driver.findElement(By.cssSelector("[placeholder=\"Select Country\"]")),"india").build().perform();

        WebDriverWait wait2=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(@class,'ta-item')])[2]")));

        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector(".action__submit")).click();
        Thread.sleep(5000);

        WebElement exp=driver.findElement(By.xpath("//h1[@class='hero-primary']"));
        Assert.assertTrue(exp.getText().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

}
}
