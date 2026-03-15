package amazonProject;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_010_CartUpdateValidation extends TC_002_loginSuccessfull
{
	@Test
	public void cartValidation () throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		
		  // Open Cart
		  
		WebElement cartBtn = wait.until(
		        ExpectedConditions.elementToBeClickable(By.id("nav-cart"))
		);
		cartBtn.click();

		System.out.println("Cart Page Title: " + driver.getTitle());

		  // Verify Item Present in Cart
		List<WebElement> cartItems = wait.until(
		        ExpectedConditions.numberOfElementsToBeMoreThan(
		                By.cssSelector("div.sc-list-item"), 0
		        )
		);

		Assert.assertTrue(cartItems.size() > 0, "No items found in cart");
		System.out.println("Items found in cart: " + cartItems.size());

		  // Increase Quantity ( + )
		List<WebElement> addQtyBtns = driver.findElements(
		        By.cssSelector("span.a-icon.a-icon-small-add")
		);

		Assert.assertTrue(addQtyBtns.size() > 0, "Increase quantity button not found");
		addQtyBtns.get(0).click();

		System.out.println("Quantity increased");

		   //Wait for Cart Refresh
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		        By.cssSelector("div.sc-loading")
		));

		  // Remove Item from Cart
		List<WebElement> deleteBtns = wait.until(
		        ExpectedConditions.numberOfElementsToBeMoreThan(
		                By.xpath("//input[@value='Delete']"), 0));
		deleteBtns.get(0).click();
		System.out.println("Item removed from cart");

		   //Verify Cart Empty
		WebElement emptyCartMsg = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//h2[contains(text(),'Your Amazon Cart is empty')]")
		        )
		);

		Assert.assertTrue(emptyCartMsg.isDisplayed(), "Cart is NOT empty");

		System.out.println("Cart update and removal validated successfully ");
}
}
