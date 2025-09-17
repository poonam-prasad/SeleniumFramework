package com.testingproject.Tests;

import com.testingproject.TestComponents.BaseTest;
import com.testingproject.pageObjects.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class Test1 extends BaseTest {

    @Test(dataProvider = "getData",groups = {"Purchase"})
    public void testPlaceOrder(HashMap<String,String > input) throws InterruptedException, IOException {
        //String expPdtName="ADIDAS ORIGINAL";
        //ProductCatalog productCatalog=landingPage.loginApplication(userName,password);
        ProductCatalog productCatalog=landingPage.loginApplication(input.get("userName"),input.get("password"));

        List<WebElement> products=productCatalog.getProductsList();
        productCatalog.addToCart(input.get("pdtName"));
        CartPage cartPage=productCatalog.goToCartPage();
        Thread.sleep(5000);

        Boolean cartPdtPresence=cartPage.cartHeaderCheck(input.get("pdtName"));
        Assert.assertTrue(cartPdtPresence);

        CheckoutPage checkoutPage=cartPage.clickOnCheckout();
        checkoutPage.selectCountry("india");
        //Thread.sleep(3000);

        ConfirmationPage confirmationPage=checkoutPage.submitOrder();
        String confirmationMsg=confirmationPage.verifyConfirmationMsg();

        Thread.sleep(2000);

        Assert.assertTrue(confirmationMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }

    @Test(dependsOnMethods = {"testPlaceOrder"})
    public void orderHistoryTests(){
        ProductCatalog productCatalog=landingPage.loginApplication("poonamprasad94@gmail.com","Test@123");
        OrderPage orderPage=productCatalog.goToOrderPage();
        boolean match=orderPage.verifyProductDisplay("ADIDAS ORIGINAL");
        Assert.assertTrue(match);
    }

    @DataProvider
    public Object[][] getData() throws IOException {

        List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"/src/test/java/com/testingproject/Data/PurchaseOrder.json");
        return new Object[][]
                {{data.get(0)},{data.get(1)}};
    }


 /* @DataProvider
    public Object[][] getData(){
        HashMap<String,String> map=new HashMap<>();
        map.put("userName","poonamprasad94@gmail.com");
        map.put("password","Test@123");
        map.put("pdtName","ADIDAS ORIGINAL");

        HashMap<String,String> map1=new HashMap<>();
        map1.put("userName","TestingSonam@gmail.com");
        map1.put("password","Test@123");
        map1.put("pdtName","ZARA COAT 3");

        return new Object[][]
                {{map},{map1}};
    }*/
}
