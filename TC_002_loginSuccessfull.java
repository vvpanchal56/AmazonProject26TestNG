package amazonProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_002_loginSuccessfull 
{
	ChromeDriver driver = new ChromeDriver();

	@BeforeClass
    public void setup() throws InterruptedException {
		 //driver.get("www.google.com");
  	  driver.get("https://www.amazon.in/ap/signin?openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2Fref%3Drhf_sign_in&openid.assoc_handle=inflex&openid.pape.max_auth_age=0");
	      driver.manage().window().maximize();
	      Thread.sleep(5000);
	      
	}
	      @Test
	      public void logInWithValidCred() throws InterruptedException {
          
           WebElement emailIdText=   driver.findElement(By.cssSelector("#ap_email_login"));
           emailIdText.sendKeys("vaibhavpanchal1993@gmail.com");
           Thread.sleep(2000);
           WebElement continueBtn= driver.findElement(By.cssSelector("#continue"));
           continueBtn.click();
           Thread.sleep(2000);
           WebElement passwordText=  driver.findElement(By.cssSelector("#ap_password"));
           passwordText.sendKeys("Vaibhav@12345");
           Thread.sleep(2000);
           WebElement signBtn= driver.findElement(By.cssSelector("#signInSubmit"));
           signBtn.click();
           Thread.sleep(2000);
           try {
        	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        	    WebElement otpBtn = wait.until(
        	            ExpectedConditions.presenceOfElementLocated(
        	                    By.id("cvf-submit-otp-button")));
        	    otpBtn.click();
        	    System.out.println("OTP Submit button clicked");
        	} catch (TimeoutException e) {
        	    System.out.println("OTP page not displayed – skipping OTP step");
        	}
           //  OTP
          /* WebElement oTPSubmtBtn= driver.findElement(By.cssSelector("#cvf-submit-otp-button"));
           if (oTPSubmtBtn.isDisplayed()) {
        	   oTPSubmtBtn.click();
        	    System.out.println("OTP Submit button clicked");
        	} else {
        	    System.out.println("OTP Submit button not present – skipped");
        	}
          
           Thread.sleep(2000);
           */
           String expectedTitle ="Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
           String actualTitle = driver.getTitle();
           System.out.println(actualTitle);
           Assert.assertEquals(actualTitle, expectedTitle,
                   "Amazon home page title mismatch");
           
	      }
	      @AfterClass
	      public void tearDown() {
	         // driver.quit();
	      }
}
