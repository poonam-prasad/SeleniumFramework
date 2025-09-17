package com.testingproject.Tests;

import com.testingproject.TestComponents.BaseTest;
import com.testingproject.TestComponents.RetryAnalyzer;
import com.testingproject.pageObjects.CartPage;
import com.testingproject.pageObjects.ProductCatalog;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidations extends BaseTest {

    @Test(groups={"errorTests"},retryAnalyzer = RetryAnalyzer.class)
    public void verifyLoginErrorMsg() throws InterruptedException, IOException {

        landingPage.loginApplicationError("poonamprasad94@gmail.com", "wrong@123");
        Assert.assertEquals(landingPage.getErrorMsg(), "Incorrect email or password.");
        System.out.println("Modifications");
        System.out.println("Modifications from develop branch");
    }

    @Test(groups={"errorTests"})
    public void verifyCartItem() throws InterruptedException, IOException {
        String expPdtName = "ADIDAS ORIGINAL";
        ProductCatalog productCatalog = landingPage.loginApplication("TestingSonam@gmail.com", "Test@123");

        List<WebElement> products = productCatalog.getProductsList();
        productCatalog.addToCart(expPdtName);
        CartPage cartPage = productCatalog.goToCartPage();
        Thread.sleep(5000);

        Boolean cartPdtPresence = cartPage.cartHeaderCheckNegative();
        Assert.assertFalse(cartPdtPresence);
    }
}
