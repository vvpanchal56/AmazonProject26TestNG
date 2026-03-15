package amazonProject;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_011_validateCheckoutProcess extends TC_002_loginSuccessfull
{

	@Test
	public void validateCheckoutProcess() throws InterruptedException {
		WebElement cartLink= driver.findElement(By.cssSelector("#nav-cart-count"));
		cartLink.click();
		String expectedTitle ="Amazon.in Shopping Cart";
        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);
        Assert.assertEquals(actualTitle, expectedTitle,
                "Amazon home page title mismatch");
        
        WebElement itemToPurchase = driver.findElement(By.xpath("(//span[@class='a-truncate-cut'])[1]"));
        String itemToPurchaseText=itemToPurchase.getText();
        Assert.assertTrue(itemToPurchaseText.contains("HP H200"), "Item text does not contain expected text: "+itemToPurchaseText);
        System.out.println(itemToPurchaseText);
        WebElement proceedToBuyBTN= driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
        proceedToBuyBTN.click();
        Thread.sleep(2000);
        
     // Locate the element
        WebElement adressHome = driver.findElement(By.cssSelector("#deliver-to-address-text"));
        // Get the text of the element
        String adressHomeText = adressHome.getText();
        // Assert that the text contains the desired substring
        Assert.assertTrue(adressHomeText.contains("Sai Kunj,Sarve no.1344"), "Item text does not contain expected text: " + adressHomeText);
        System.out.println(adressHomeText);
        WebElement subTotal = driver.findElement(By.cssSelector("#subtotals"));
        String subTotalText = subTotal.getText();
        Assert.assertTrue(subTotalText.contains("Order Total"), "Item text does not contain expected text: " + subTotalText);
        System.out.println(subTotalText);
        Thread.sleep(2000);

        WebElement paymentMethod = driver.findElement(By.xpath("(//h2[normalize-space()='Payment method'])[2]"));
        String paymentMethodText = paymentMethod.getText();
        Assert.assertTrue(paymentMethodText.contains("Payment method"), "Item text does not contain expected text: " + paymentMethodText);
        System.out.println(paymentMethodText);
        Thread.sleep(2000);

        WebElement CcOrDebitCard = driver.findElement(By.xpath("//input[@value='SelectableAddCreditCard']"));
        CcOrDebitCard.click();
        Thread.sleep(2000);

        WebElement reviewAndShipping = driver.findElement(By.xpath("(//h2[normalize-space()='Review items and shipping'])[2]"));
        
        String reviewAndShippingText = reviewAndShipping.getText();
        Assert.assertTrue(reviewAndShippingText.contains("Review "), "Item text does not contain expected text: " + reviewAndShippingText);
        System.out.println(reviewAndShippingText);

	}
}
