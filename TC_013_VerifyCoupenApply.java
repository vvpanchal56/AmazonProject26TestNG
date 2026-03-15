package amazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_013_VerifyCoupenApply extends BaseClass
{
@Test
public void verifyCoupenApply() throws InterruptedException
{WebElement cartLink= driver.findElement(By.cssSelector("#nav-cart-count"));
cartLink.click();
String expectedTitle ="Amazon.in Shopping Cart";
String actualTitle = driver.getTitle();
System.out.println(actualTitle);
Assert.assertEquals(actualTitle, expectedTitle,
        "Amazon home page title mismatch");
Thread.sleep(2000);
WebElement proceedToBuyBTN= driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
proceedToBuyBTN.click();
Thread.sleep(2000);

//Amazon Pay Balance
WebElement amazonPayBalance= driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
amazonPayBalance.click();
WebElement applycode= driver.findElement(By.name("ppw-claimCode"));
applycode.sendKeys("A1234");
Thread.sleep(2000);
WebElement applyBTN=driver.findElement(By.xpath("(//input[@class='a-button-input'])[2]"));
applyBTN.click();
Thread.sleep(2000);
WebElement errorText=driver.findElement(By.xpath("((//div[@class='a-column a-span12 pmts-error-message-inline'])//div)[3]"));
String actualText=errorText.getText();
String expectedText="The promotional code you entered is not valid.";
Assert.assertEquals(actualText, expectedText);
System.out.println(actualText);

WebElement clickPaymentBTN=driver.findElement(By.cssSelector("#checkout-primary-continue-button-id"));
clickPaymentBTN.click();
	
}
}
