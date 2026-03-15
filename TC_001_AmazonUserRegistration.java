package amazonProject;

//import java.time.Duration;

import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_001_AmazonUserRegistration 
{		ChromeDriver driver = new ChromeDriver();

	@BeforeClass
    public void setup() throws InterruptedException {
		 //driver.get("www.google.com");
		driver.get("https://www.amazon.com/ap/register?openid.pape.max_auth_age=0&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&pageId=usflex&ignoreAuthState=1&openid.assoc_handle=usflex&openid.mode=checkid_setup&openid.ns.pape=http%3A%2F%2Fspecs.openid.net%2Fextensions%2Fpape%2F1.0&prepopulatedLoginId=&failedSignInCount=0&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&disableLoginPrepopulate=1&switch_account=signin&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
	      driver.manage().window().maximize();
	      Thread.sleep(5000);
    }
  @Test
  public void testCase1() throws InterruptedException 
  {
     // driver.get("https://www.amazon.in/gp/css/homepage.html?ref_=nav_em_ya_0_1_1_36");   
	 // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

      WebElement customerName = driver.findElement(By.cssSelector("#ap_customer_name"));
      customerName.sendKeys("Vaibhav Panchal");
      Thread.sleep(1000);
      
      WebElement customerEmail = driver.findElement(By.cssSelector("#ap_email"));
      customerEmail.sendKeys("panchalvaibhav569@gmail.com");
      Thread.sleep(1000);
      
      
      WebElement passwordCustmr = driver.findElement(By.cssSelector("#ap_password"));
      passwordCustmr.sendKeys("Test@123");
      Thread.sleep(2000);
      
      WebElement passwordCustmrCheck = driver.findElement(By.cssSelector("#ap_password_check"));
      passwordCustmrCheck.sendKeys("Test@123");
      Thread.sleep(2000);
      
      
      WebElement continueBtn = driver.findElement(By.cssSelector("#continue"));
     // WebElement continueBtn = driver.findElement(By.xpath("//input[@id='continue']"));
      //continueBtn.sendKeys(Keys.ENTER);
      continueBtn.click();
      //otp unable to click on otp send button(manually done)
      Thread.sleep(50000);
      
      WebElement verifyEmailOtpBtn = driver.findElement(By.cssSelector("#cvf-submit-otp-button"));
      verifyEmailOtpBtn.click();
      
      Thread.sleep(50000);
      
      
      WebElement addMobNumb = driver.findElement(By.cssSelector("input#cvfPhoneNumber"));
      addMobNumb.sendKeys("9860209006");
      
      Thread.sleep(5000);
      
      WebElement addMobNumbBtn = driver.findElement(By.cssSelector("#a-autoid-0"));
      addMobNumbBtn.click();
      
      Thread.sleep(60000);
      
      WebElement createAccountBtn = driver.findElement(By.cssSelector("#cvf-submit-otp-button"));
      createAccountBtn.click();
      
      Thread.sleep(10000);
      System.out.println(createAccountBtn.getText() +"Successfull");
      
    /*  WebElement oTPcontinueBtn = driver.findElement(By.cssSelector("#cvf-submit-otp-button input.a-button-input"));
      oTPcontinueBtn.click();
      Thread.sleep(30000);
      WebElement submitCodeBtn = driver.findElement(By.cssSelector("#cvf-submit-otp-button input.a-button-input"));
      submitCodeBtn.click();
      Thread.sleep(10000);
      WebElement newPassText = driver.findElement(By.cssSelector("#ap_fpp_password"));
      newPassText.sendKeys("Test@123");
      
      WebElement passAgainText = driver.findElement(By.cssSelector("#ap_fpp_password_check"));
      passAgainText.sendKeys("Test@123");
      
      Thread.sleep(3000);
      
      WebElement signInBtn = driver.findElement(By.cssSelector("#continue"));
      signInBtn.click();
      Thread.sleep(3000);

      
      */
      
  }
  @AfterClass
  public void tearDown() {
     // driver.quit();
  }
}
