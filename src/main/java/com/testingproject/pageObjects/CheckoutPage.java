package com.testingproject.pageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;
    public CheckoutPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css="[placeholder=\"Select Country\"]")
    private WebElement country;

    @FindBy(css=".action__submit")
    private WebElement submitBtn;

    @FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
     private WebElement selectCountry;

    public void selectCountry(String countryName){
        Actions action=new Actions(driver);
        action.sendKeys(country,"india").build().perform();

        selectCountry.click();

    }

    public ConfirmationPage submitOrder()
    {
        submitBtn.click();
        ConfirmationPage confirmationPage=new ConfirmationPage(driver);
        return confirmationPage;
    }


}
