package amazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_014_VerifyLastOrderPurchase extends TC_002_loginSuccessfull
{
@Test
public void verifyLastOrderPurchase() throws InterruptedException
{
	Actions actions = new Actions(driver);
    WebElement accountList = driver.findElement(By.cssSelector("#nav-link-accountList"));
    actions.moveToElement(accountList).perform();
    Thread.sleep(3000);
    WebElement yourOrder= driver.findElement(By.xpath("//div[@id='nav-al-your-account']/ul/li[4]"));
    yourOrder.click();
    Thread.sleep(3000);
    WebElement placeOrder=driver.findElement(By.xpath("//span[text()='0 orders']"));
    String actualPlaceOrder=placeOrder.getText();
    String expectedplaceOrder="0 orders";
    Assert.assertEquals(actualPlaceOrder, expectedplaceOrder);
    System.out.println("Final result for your last 1 year  ="+actualPlaceOrder);
}

}
