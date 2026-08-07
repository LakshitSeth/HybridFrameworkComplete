package lakshitSeth.Tests;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import lakshitSeth.pageObjects.landingPage;

public class standAloneTest {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		
		landingPage lp = new landingPage(driver);
		
		driver.manage().window().maximize();
		
		String Username = "tester.lakshitseth@gmail.com";
		String Password = "Tester@123";
		String[] productNames = {"ZARA COAT 3", "IPHONE 13 PRO"};

	
		driver.findElement(By.id("userEmail")).sendKeys(Username);
		driver.findElement(By.id("userPassword")).sendKeys(Password);
		driver.findElement(By.id("login")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Loop through the array to find and click each product
		for (String productName : productNames) {
		    // Re-fetch the elements to prevent StaleElementReferenceException after page updates
		    List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		    
		    WebElement prod = products.stream()
		        .filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName))
		        .findFirst()
		        .orElse(null);
		    
		    if (prod != null) {
		        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		        
		        // Wait for spinner and toast animation to clear before next iteration
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		    }
		}

		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector(".totalRow button"))));
		
		
		List<String> expectedProducts = Arrays.asList("ZARA COAT 3", "IPHONE 13 PRO");

		// Fetch all actual items currently visible in the cart
		List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartSection h3"));

		// Verify that every expected product is present in the cart items list
		boolean match = expectedProducts.stream()
		    .allMatch(expectedName -> cartItems.stream()
		        .anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(expectedName)));
		
		System.out.println(match);

		Assert.assertTrue(match, "Some selected products are missing from the cart.");
		
		Actions a = new Actions(driver);
		a.scrollToElement(driver.findElement(By.cssSelector(".totalRow button")));
		
		driver.findElement(By.cssSelector(".totalRow button")).click(); 
		 
		
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()=' India']")));
		driver.findElement(By.xpath("//span[text()=' India']")).click();
		driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
		
		Assert.assertEquals(driver.findElement(By.cssSelector(".hero-primary")).getText(), "Thankyou for the order.");
		
		driver.close();
		
		
	}

}
