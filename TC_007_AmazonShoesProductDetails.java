package amazonProject; 
import java.time.Duration; 
import java.util.List; 
import org.openqa.selenium.By; 
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.chrome.ChromeDriver; 
import org.openqa.selenium.chrome.ChromeOptions; 
import org.openqa.selenium.support.ui.ExpectedConditions; 
import org.openqa.selenium.support.ui.WebDriverWait; 
import org.testng.Assert; 
import org.testng.annotations.Test; 
public class TC_007_AmazonShoesProductDetails 
{ 
WebDriver driver; 
WebDriverWait wait; 
@Test 
public void verifyShoesProductDetails() { 
ChromeOptions options = new ChromeOptions(); 
options.addArguments("--disable-blink-features=AutomationControlled"); 
options.addArguments("--start-maximized"); 
WebDriver driver = new ChromeDriver(options); 
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30)); 
try { 
driver.get("https://www.amazon.in"); 
// Search shoes 
wait.until(ExpectedConditions.presenceOfElementLocated( 
By.id("twotabsearchtextbox"))).sendKeys("shoes"); 
driver.findElement(By.id("nav-search-submit-button")).click(); 
// Wait for results 
wait.until(ExpectedConditions.presenceOfElementLocated( 
By.cssSelector("div.s-main-slot"))); 
// Scroll to load products 
JavascriptExecutor js = (JavascriptExecutor) driver; 
js.executeScript("window.scrollBy(0,800);"); 
// Select first visible product 
List<WebElement> products = 
driver.findElements(By.cssSelector("a.a-link-normal.s-no-outline")); 
WebElement firstProduct = null; 
for (WebElement product : products) { 
if (product.isDisplayed() && product.isEnabled()) { 
firstProduct = product; 
break; 
} 
} 
Assert.assertNotNull(firstProduct, "No product found"); 
js.executeScript("arguments[0].click();", firstProduct); 
// ===== PRICE (MANDATORY) ===== 
Assert.assertTrue(wait.until( 
ExpectedConditions.presenceOfElementLocated( 
By.cssSelector("span.a-price-whole"))).isDisplayed(), 
"Price not displayed"); 
// ===== REVIEWS (OPTIONAL) ===== 
List<WebElement> reviews = 
driver.findElements(By.id("acrCustomerReviewText")); 
if (!reviews.isEmpty()) { 
System.out.println("Reviews available"); 
} else { 
System.out.println("Reviews not available"); 
} 
// ===== DESCRIPTION (OPTIONAL) ===== 
boolean descriptionFound = 
!driver.findElements(By.id("productDescription")).isEmpty() 
|| !driver.findElements(By.id("feature-bullets")).isEmpty() 
|| !driver.findElements(By.id("aplus")).isEmpty(); 
if (descriptionFound) { 
System.out.println("Product description available"); 
} else { 
System.out.println("Product description not available"); 
} 
} finally { 
driver.quit(); 
} 
} 
} 

