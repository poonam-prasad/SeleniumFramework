package com.testingproject.pageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderPage extends AbstractComponent {

    WebDriver driver;
    public OrderPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//tbody//tr//td[2]")
    List<WebElement> productNames;


    public Boolean verifyProductDisplay(String pdtName){
        Boolean match=productNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(pdtName));
        return match;
    }
}
