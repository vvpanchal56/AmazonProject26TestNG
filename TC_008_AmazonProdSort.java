package amazonProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_008_AmazonProdSort 
{
	 @Test
	 public void verifyProductSorting() {

	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-blink-features=AutomationControlled");
	        options.addArguments("--start-maximized");

	        WebDriver driver = new ChromeDriver(options);
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        try {
	            // Open Amazon
	            driver.get("https://www.amazon.in");

	            // Search shoes
	            wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")))
	                    .sendKeys("shoes");
	            driver.findElement(By.id("nav-search-submit-button")).click();

	            // Wait for results
	            wait.until(ExpectedConditions.presenceOfElementLocated(
	                    By.cssSelector("div.s-main-slot")));

	            // Verify sorting options
	            verifySortOption(driver, wait, "Price: Low to High");
	            verifySortOption(driver, wait, "Price: High to Low");
	            verifySortOption(driver, wait, "Avg. Customer Review");

	            System.out.println(" Sorting dropdown options verified successfully");

	        } catch (Exception e) {
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        } finally {
	            driver.quit();
	        }
	    }

	    // ---------------- HELPER METHOD ----------------
	    private void verifySortOption(WebDriver driver, WebDriverWait wait, String option) {

	        WebElement sortDropdown = wait.until(
	                ExpectedConditions.presenceOfElementLocated(By.id("s-result-sort-select")));

	        Select select = new Select(sortDropdown);
	        select.selectByVisibleText(option);

	        // Wait for page refresh after sorting
	        wait.until(ExpectedConditions.stalenessOf(sortDropdown));
	        wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.cssSelector("div.s-main-slot")));

	        // Verify products are displayed
	        List<WebElement> products = driver.findElements(
	                By.cssSelector("div[data-component-type='s-search-result']"));

	        Assert.assertTrue(products.size() > 0,
	                "No products displayed after sorting: " + option);

	        System.out.println("✔ Sorting applied successfully: " + option);
	    }
	 }

