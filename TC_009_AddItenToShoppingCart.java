package amazonProject;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_009_AddItenToShoppingCart extends BaseClass
{
@Test
public void addItemToShop() throws InterruptedException
{
	WebElement searchText = driver.findElement(By.cssSelector("input[type='text']"));
	searchText.sendKeys("Shoes"+(Keys.ENTER));
	
	String expectedSearchResult="Amazon.in : Shoes";
	String actualSearchResult= driver.getTitle();
	System.out.println(actualSearchResult);
	Assert.assertEquals(expectedSearchResult, actualSearchResult,"Result Mismatch so failed Test Case");
	
	// Find all product listings
	List<WebElement> products = driver.findElements(By.cssSelector("div[data-component-type='s-search-result']"));

	// Verify at least one product is displayed
	Assert.assertTrue(products.size() > 0,
	        "Product listings are NOT displayed");
	System.out.println(products.size());

	// Optional: verify first product is visible
	Assert.assertTrue(products.get(0).isDisplayed(),
	        "First product is not visible");

	System.out.println("Product listings are displayed");
	
	//Click on any product
	products.get(0).click();
	Thread.sleep(5000);
	System.out.println(products.get(0).getText());
	
	Set<String> windows = driver.getWindowHandles();
    for (String win : windows) {
        driver.switchTo().window(win);
    }
	JavascriptExecutor js = (JavascriptExecutor) driver; 
	js.executeScript("window.scrollBy(0,800);"); 
	Thread.sleep(5000);
	WebElement addToCart =driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
	addToCart.click();
	
	//Added to cart //h1[normalize-space()='Added to cart']
	WebElement addedToCart =driver.findElement(By.xpath("//h1[normalize-space()='Added to cart']"));
	System.out.println("Is Item got added to Cart?" +addedToCart.getText());
	String expectedCartResult="Added to cart";
	String actualCartResult= addedToCart.getText();
	Assert.assertEquals(expectedCartResult, actualCartResult,"Result Mismatch so failed Test Case");

	
}

}
