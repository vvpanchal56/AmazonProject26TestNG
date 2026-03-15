package amazonProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_015_VerifyCartOrder extends BaseClass
{
@Test
public void verifyCartOrder()
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	
	  // Open Cart
	  
	WebElement cartBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(By.id("nav-cart"))
	);
	cartBtn.click();

	System.out.println("Cart Page Title: " + driver.getTitle());
	
	WebElement cartPage=driver.findElement(By.xpath("//h3[normalize-space()='Your Amazon Cart is empty']"));
	String actualCartPageText=cartPage.getText();
	String expectedCartPageText="Your Amazon Cart is empty";
	Assert.assertEquals(actualCartPageText,expectedCartPageText);
	System.out.println(actualCartPageText);
	
	
}
}
