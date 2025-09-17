package com.testingproject.pageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalog extends AbstractComponent {

    WebDriver driver;

    public ProductCatalog(WebDriver driver){
        super(driver);
       this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".mb-3")
    List<WebElement> products;

    @FindBy(css="..ng-animating")
    WebElement spinner;

    By productsBy=By.cssSelector(".mb-3");
    By addToCart=By.cssSelector(".card-body button:last-of-type");
    By toastMsg=By.id("toast-container");


    public List<WebElement> getProductsList(){
        waitForElementAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String pdtName){
        WebElement reqPdt=getProductsList().stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(pdtName)).findFirst().orElse(null);
        return reqPdt;
    }

    public void addToCart(String productName) throws InterruptedException{
        WebElement prod=getProductByName(productName);
        prod.findElement(addToCart).click();
        waitForElementAppear(toastMsg);
        waitForElementDisappear(spinner);

    }

}
