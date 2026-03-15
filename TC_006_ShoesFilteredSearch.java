package amazonProject;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_006_ShoesFilteredSearch 
{ ChromeDriver driver= new ChromeDriver();;


@BeforeClass
public void setup() throws InterruptedException {
	driver.get("https://www.amazon.in/");
    driver.manage().window().maximize();
    Thread.sleep(5000);
    
}

@Test
public void verifyShoesSearchWithFilters() throws InterruptedException {
	{

    
    WebElement searchText=driver.findElement(By.cssSelector("input[type='text']"));
    		searchText.sendKeys("Shoes");
    		Thread.sleep(5000);
    		List <WebElement> listAutosuggestion =driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
    		int count=listAutosuggestion.size();
    		System.out.println(count);
    		listAutosuggestion.get(0).click();
    	    WebElement brandSparxCheckbox=driver.findElement(By.xpath("//a[contains(@aria-label,'SPARX')]"));
    	    brandSparxCheckbox.click();
    	    Thread.sleep(2000);
    	    WebElement priceFilter=driver.findElement(By.xpath("//li[@id='p_36/dynamic-picker-2']"));
    	    priceFilter.click();
    	    Thread.sleep(2000);
    	    WebElement discountAll=driver.findElement(By.xpath("//li[@id='p_n_deal_type/26921224031']"));
    	    discountAll.click();
    	    Thread.sleep(2000);
    	    WebElement sizeOfShoes=driver.findElement(By.xpath("//span[text()='8']"));
    	    sizeOfShoes.click();
    	    Thread.sleep(2000);
    	    WebElement colourOfShoes=driver.findElement(By.xpath("//li[@id='p_n_size_two_browse-vebin/2022300031']"));
    	    colourOfShoes.click();
    	    Thread.sleep(2000);
    	    WebElement shoesForMen=driver.findElement(By.xpath("//li[@id='p_n_g-101015233022111/207199036031']"));
    	    shoesForMen.click();
    	    Thread.sleep(2000);
    		
    /*		
    		WebElement submitBtn = driver.findElement(By.id("nav-search-submit-button"));
    		submitBtn.click();
    Thread.sleep(5000);
    WebElement mensFashion = driver.findElement(By.xpath("//span[text()=\"Men's Fashion\"]"));
                    
    mensFashion.click();

    // 💰 Step 3: Apply Price Filter
    WebElement lowPriceFilter =driver.findElement(By.id("low-price"));
    lowPriceFilter.sendKeys("1000");
    WebElement highPriceFilter= driver.findElement(By.id("high-price"));
    highPriceFilter.sendKeys("3000");
    
    WebElement inputBtn=driver.findElement(By.cssSelector("input.a-button-input"));
    inputBtn.click();
    Thread.sleep(5000);

    // 📦 Step 4: Capture product prices
    List<WebElement> prices = driver.findElements(
            By.cssSelector("span.a-price-whole"));

    // ✅ Assertion 1: Verify results exist
    Assert.assertTrue(prices.size() > 0,
            "No shoes displayed after applying filters");

    // ✅ Assertion 2: Verify price range
    for (WebElement price : prices) {
        String priceText = price.getText().replace(",", "");
        int actualPrice = Integer.parseInt(priceText);

        Assert.assertTrue(actualPrice >= 1000 && actualPrice <= 3000,
                "Shoe price out of range: ₹" + actualPrice);
           */     
    }
}

@AfterClass
public void tearDown() {
    //driver.quit();
}

}
