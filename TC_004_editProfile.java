package amazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_004_editProfile 
{ ChromeDriver driver = new ChromeDriver();


	@BeforeClass
    public void setup() throws InterruptedException {
		 //driver.get("www.google.com");
  	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=16664102235556597224&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	      driver.manage().window().maximize();
	      Thread.sleep(5000);
	}
	
	@Test
	public void editProfileTestCase4() throws InterruptedException {
		
         
         
         Actions actions = new Actions(driver);
         WebElement accountList = driver.findElement(By.cssSelector("#nav-link-accountList"));
         actions.moveToElement(accountList).perform();

         WebElement yourAccntBtn=driver.findElement(By.xpath("//div[@id=\"nav-al-your-account\"]/ul/li[1]/a/span"));
         yourAccntBtn.click();
         Thread.sleep(2000);
         WebElement  signInSecBtn =driver.findElement(By.xpath("//h2[normalize-space()='Login & security']/ancestor::a"));
         signInSecBtn.click();

         WebElement emailIdText=   driver.findElement(By.cssSelector("#ap_email_login"));
         emailIdText.sendKeys("vaibhavpanchal1993@gmail.com");
         Thread.sleep(2000);
         WebElement continueBtn= driver.findElement(By.cssSelector("input.a-button-input"));
         continueBtn.click();
         Thread.sleep(5000);
         //Password we need to enter for security reason and we utilise element  
         WebElement passwordText=  driver.findElement(By.cssSelector("#ap_password"));
         passwordText.sendKeys("Vaibhav@12345");
         Thread.sleep(5000);

         WebElement signBtn= driver.findElement(By.cssSelector("#signInSubmit"));
         signBtn.click();
         Thread.sleep(30000);//Enter manually Mobile OTP  #cvf-submit-otp-button input.a-button-input
         
         WebElement whatsappVerifyBtn= driver.findElement(By.cssSelector("#whatsapp-button"));
         whatsappVerifyBtn.click();
         Thread.sleep(30000);
     
         WebElement mobileOTPBtn=driver.findElement(By.cssSelector("#cvf-submit-otp-button input.a-button-input"));
         mobileOTPBtn.click();
         Thread.sleep(2000);

         WebElement editNameBtn=driver.findElement(By.cssSelector("a[aria-label='Edit name']"));//a[aria-label='Edit name']
         editNameBtn.click();
         Thread.sleep(2000);

         WebElement name = driver.findElement(By.cssSelector("#ap_customer_name"));
         name.clear();
         name.sendKeys("Vaibhav Panchal QA");
         Thread.sleep(2000);

         WebElement submitBtn =driver.findElement(By.cssSelector("input.a-button-input"));
         submitBtn.click();
         Thread.sleep(2000);
     String expectedText= "Name updated.";
     		
    		 String actualTex = driver.findElement(By.cssSelector("#SUCCESS_MESSAGES div.a-alert-content")).getText();
    		
    		 Assert.assertEquals(actualTex, expectedText,
                     "Amazon home page title mismatch");
         
     }
	
	@AfterClass
    public void tearDown() {
       // driver.quit();
    }
}
