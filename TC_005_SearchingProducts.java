package amazonProject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_005_SearchingProducts 
{
	ChromeDriver driver = new ChromeDriver();

	@BeforeMethod
    public void setup() throws InterruptedException {
		 //driver.get("www.google.com");
  	  driver.get("https://www.amazon.in/");
	      driver.manage().window().maximize();
	      Thread.sleep(5000);
	}
@Test
 public void searchProductTest5() throws InterruptedException {
	
	WebElement searchText = driver.findElement(By.cssSelector("input[type='text']"));
	searchText.sendKeys("Shoes"+(Keys.ENTER));
	
	String expectedSearchResult="Amazon.in : Shoes";
	String actualSearchResult= driver.getTitle();
	System.out.println(actualSearchResult);
	Assert.assertEquals(expectedSearchResult, actualSearchResult,"Result Mismatch so failed Test Case");
	
	
	
}
@AfterMethod
public void tearDown() {
   // driver.quit();
}

}
