package lakshitSeth.Tests;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import lakshitSeth.TestComponents.BaseTest;
import lakshitSeth.TestComponents.RetryFlaky;
import lakshitSeth.pageObjects.CartPage;
import lakshitSeth.pageObjects.productCatalogue;

public class errorValidations extends BaseTest{
	
	ExtentReports extent ; 

	@Test(groups = {"ErrorHandling"} , retryAnalyzer = RetryFlaky.class)
	public void loginErrorValidation() throws IOException {
			
		lp.loginApplication("tester.lakshitseth@gmail.com", "Tester@113") ;  
		Assert.assertEquals("Incorrect email password.", lp.getErrorMessage()) ;
		
		}

		@Test
		public void productErrorValidation()
		{
			
			String Username = "yoptester@gmail.com";
			String Password = "Tester@123";
			String[] productNames = {"ZARA COAT 3", "IPHONE 13 PRO"};
			
			productCatalogue pc =lp.loginApplication(Username, Password);
			
			//productCatalogue pc = new productCatalogue(driver);
			
			// Loop through the array to find and click each product
			for (String productName : productNames) {
			    // Re-fetch the elements to prevent StaleElementReferenceException after page updates
			    List<WebElement> products = pc.getProductList();
			    
			    
			    if (pc.getProductByName(productName) != null) {
			    	
			    	pc.addProductToCart(productName);
			      // Wait for spinner and toast animation to clear before next iteration
			        pc.waitingNeeded();
			    }
			}

			
			CartPage cp= pc.goToCart();		
					
			List<String> expectedProducts = Arrays.asList("ZARA COAT 333", "IPHONE 13 PRO");
			
			//CartPage cp = new CartPage(driver);
			boolean match = cp.verifyProductDisplay(expectedProducts);
			
			System.out.println(match);
			
			Assert.assertFalse(match);

			//Assert.assertTrue(match, "Some selected products are missing from the cart.");		

		}

}
