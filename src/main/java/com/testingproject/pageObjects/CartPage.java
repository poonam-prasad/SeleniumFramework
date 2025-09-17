package com.testingproject.pageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponent {

    public WebDriver driver;

    public CartPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".cartSection h3")
    List<WebElement> cartPdtName;

    @FindBy(xpath = "//button[text()='Checkout']")
    WebElement checkoutBtn;

    public Boolean cartHeaderCheck(String productName) {
        Boolean match = cartPdtName.stream().anyMatch(pdtName -> pdtName.getText().equalsIgnoreCase(productName));
       return match;
    }

    public Boolean cartHeaderCheckNegative() {
        Boolean match = cartPdtName.stream().anyMatch(pdtName -> pdtName.getText().equalsIgnoreCase("ADIDAS ORIGINAL1"));
        return match;
    }

    public CheckoutPage clickOnCheckout(){
        checkoutBtn.click();
        CheckoutPage checkoutPage=new CheckoutPage(driver);
        return checkoutPage;
    }
}
