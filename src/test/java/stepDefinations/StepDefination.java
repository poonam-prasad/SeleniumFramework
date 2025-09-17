package stepDefinations;

import com.testingproject.TestComponents.BaseTest;
import com.testingproject.pageObjects.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class StepDefination extends BaseTest {

    public LandingPage landingPage;
    public ProductCatalog productCatalog;
    public ConfirmationPage confirmationPage;

    @Given("I landed on eComm page")
    public void I_landed_on_eComm_page() throws IOException {
        landingPage=launchApp();
    }

    @Given("^Logged with name (.+) and password (.+)$")
    public void Logged_with_name_and_password(String name,String password){
         productCatalog=landingPage.loginApplication(name,password);
    }

    @When("^I add product (.+) to cart$")
    public void I_add_product_to_cart(String pdtName) throws InterruptedException {
        List<WebElement> products=productCatalog.getProductsList();
        productCatalog.addToCart(pdtName);
    }

    @When("^Checkout (.+) and submit order$")
    public void Checkout_and_submit_order(String pdtName) throws InterruptedException {
        CartPage cartPage=productCatalog.goToCartPage();
        Thread.sleep(5000);

        Boolean cartPdtPresence=cartPage.cartHeaderCheck(pdtName);
        Assert.assertTrue(cartPdtPresence);

        CheckoutPage checkoutPage=cartPage.clickOnCheckout();
        checkoutPage.selectCountry("india");
        confirmationPage=checkoutPage.submitOrder();
    }

    @Then("{string} message is displayed")
    public void message_is_displayed(String string ) throws InterruptedException {
        String confirmationMsg=confirmationPage.verifyConfirmationMsg();
        Thread.sleep(2000);
        Assert.assertTrue(confirmationMsg.equalsIgnoreCase(string));
    }
    @Then("{string} error message displayed")
    public void error_message_displayed(String string){
        Assert.assertEquals(landingPage.getErrorMsg(), string);
        driver.close();
    }

}
