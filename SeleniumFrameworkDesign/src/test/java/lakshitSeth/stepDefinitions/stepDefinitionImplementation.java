package lakshitSeth.stepDefinitions;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lakshitSeth.TestComponents.BaseTest;
import lakshitSeth.pageObjects.CartPage;
import lakshitSeth.pageObjects.checkOutPage;
import lakshitSeth.pageObjects.confirmationPage;
import lakshitSeth.pageObjects.landingPage;
import lakshitSeth.pageObjects.productCatalogue;

public class stepDefinitionImplementation extends BaseTest{
	
				public landingPage lp ;
				public productCatalogue pc ; 
				
				public String[] productNames = {"ZARA COAT 3", "IPHONE 13 PRO"} ;
				public List<String> expectedProducts = Arrays.asList("ZARA COAT 3", "IPHONE 13 PRO") ;
				
				public CartPage cp ;
				public checkOutPage cop ; 
				public confirmationPage cfp ; 
	
				@Given ("I landed on eCommerce Website")
				public void I_landed_on_eCommerce_Website() throws IOException
				{
					lp =  launchApplication() ;
				}
				
				@Given ("^Logged in with username (.+) and password (.+)$")
				public void logged_in_with_username_password(String Username , String Password)
				{
					 pc =lp.loginApplication(Username, Password) ;
				}
				
				@When ("I add products to cart")
				public void i_add_product_to_cart()
				{
					
					for (String productName : productNames) {
					    // Re-fetch the elements to prevent StaleElementReferenceException after page updates
					    List<WebElement> products = pc.getProductList();
					    
					    
					    if (pc.getProductByName(productName) != null) {
					    	
					    	pc.addProductToCart(productName);
					      // Wait for spinner and toast animation to clear before next iteration
					        pc.waitingNeeded();
					    }
					}

					
				}
				
				@And ("checkout products & submit order")
				public void checkout_submit_order()
				{
					
					 cp= pc.goToCart();		
					
					boolean match = cp.verifyProductDisplay(expectedProducts);
					
					System.out.println(match);

					Assert.assertTrue(match, "Some selected products are missing from the cart.");
					
					cp.actionsneeded();
					
					cop = cp.cartCheckout();
					
					//checkOutPage cop = new checkOutPage(driver);
					cop.checkoutpagefunctionality();
					cfp= cop.submittingOrder();
					
				}
				
				@Then ("{string} message is displayed")
				public void confirmation_page_message(String string)
				{
					String visibleText = cfp.confirmationPagetext();
					Assert.assertTrue(visibleText.equalsIgnoreCase(string));
					
					System.out.println(visibleText);
				}
				

}
