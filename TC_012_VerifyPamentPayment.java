package amazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_012_VerifyPamentPayment extends TC_002_loginSuccessfull
{
@Test
public void verifyPamentPayment() throws InterruptedException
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

// Payment Method selection
WebElement paymentMethod = driver.findElement(By.xpath("(//h2[normalize-space()='Payment method'])[2]"));
String paymentMethodText = paymentMethod.getText();
Assert.assertTrue(paymentMethodText.contains("Payment method"), "Item text does not contain expected text: " + paymentMethodText);
System.out.println(paymentMethodText);
Thread.sleep(2000);

/*Amazon Pay Balance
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


//Amazon Pay UPI
WebElement amazonPayUPI= driver.findElement(By.xpath("(//input[starts-with(@id,'pp-')])[4]"));
amazonPayUPI.click();
WebElement uPIErrorText=driver.findElement(By.xpath("(//div[starts-with(@class,'a-alert')])[3]"));

String actualErrText=uPIErrorText.getText();
String expectedErrText="You will need to accept the UPI payment request from the Amazon Mobile app in the next step";
Assert.assertEquals(actualErrText, expectedErrText);
System.out.println(actualErrText);
//CC payment Method
//WebElement CcOrDebitCard = driver.findElement(By.xpath("//input[@value='SelectableAddCreditCard']"));
//CcOrDebitCard.click();
*/
//COD payment Method.
WebElement cOD= driver.findElement(By.xpath("(//input[starts-with(@id,'pp-')])[13]"));
cOD.click();
WebElement uPIErrorText=driver.findElement(By.xpath("(//div[starts-with(@class,'a-alert')])[12]"));

String actualcODErrText=uPIErrorText.getText();
String expectedcODErrText="A convenience fee of ₹10 will apply.";
Assert.assertEquals(actualcODErrText, expectedcODErrText);
System.out.println(actualcODErrText);

WebElement clickPaymentBTN=driver.findElement(By.cssSelector("#checkout-primary-continue-button-id"));
clickPaymentBTN.click();
	
WebElement pODText=driver.findElement(By.cssSelector("#payment-option-text-default"));
String actualpODMessage=pODText.getText();
String expectedpODMessage="Pay on delivery (Cash/Card)";
Assert.assertEquals(actualpODMessage,expectedpODMessage);
System.out.println(actualpODMessage);
}

}
