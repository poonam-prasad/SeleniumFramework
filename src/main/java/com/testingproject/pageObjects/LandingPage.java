package com.testingproject.pageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent {

    WebDriver driver;
    public LandingPage(WebDriver driver){
        super(driver);
       this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="userEmail")
    public WebElement userEmail;

    @FindBy(id="userPassword")
    public WebElement userPassword;

    @FindBy(id="login")
    public WebElement submitBtn;

    @FindBy(css="[aria-label=\"Incorrect email or password.\"]")
    public WebElement errorMsg;

    public ProductCatalog loginApplication(String email,String password){
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        submitBtn.click();
        ProductCatalog productCatalog=new ProductCatalog(driver);
        return productCatalog;
    }

    public void loginApplicationError(String email,String password){
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        submitBtn.click();
    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/");
    }

    public String getErrorMsg(){
        waitForElementAppear(errorMsg);
        return errorMsg.getText();
    }

}
