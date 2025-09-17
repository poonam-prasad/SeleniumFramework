package AbstractComponents;

import com.testingproject.pageObjects.CartPage;
import com.testingproject.pageObjects.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {

    WebDriver driver;

   public AbstractComponent(WebDriver driver){
       this.driver=driver;
       PageFactory.initElements(driver,this);
   }

   @FindBy(css="[routerlink*='cart']")
   WebElement cartHeader;

   @FindBy(css="[routerlink=\"/dashboard/myorders\"]")
   WebElement orderHeader;

    public void waitForElementAppear(By locator){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void waitForElementAppear(WebElement element){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void waitForElementDisappear(WebElement ele) throws InterruptedException{

       Thread.sleep(5000);
       //WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
       //wait.until(ExpectedConditions.invisibilityOf(ele));
    }
    public CartPage goToCartPage(){
        cartHeader.click();
        CartPage cartPage=new CartPage(driver);
        return  cartPage;
    }

    public OrderPage goToOrderPage(){
        orderHeader.click();
        OrderPage orderPage=new OrderPage(driver);
        return orderPage;
    }
}
