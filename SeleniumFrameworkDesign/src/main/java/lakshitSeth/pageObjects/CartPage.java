package lakshitSeth.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lakshitSeth.abstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this); // important for creating the pagefactory & using @FindBy
	}

	
	@FindBy(css=".cartSection h3")
	private List<WebElement> cartItems;
	
	
	public boolean verifyProductDisplay(List<String> expectedProducts)
	{
		boolean match = expectedProducts.stream()
			    .allMatch(expectedName -> cartItems.stream()
			        .anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(expectedName)));
		return match;
		
	}
	
	  
	 @FindBy(css=".totalRow button")
	 WebElement CheckoutElement;
	
	  public void actionsneeded() { 
	  Actions a = new Actions(driver);
	  a.scrollToElement(CheckoutElement).build().perform(); 
	  }
	 
	
	public checkOutPage cartCheckout()
	{
		CheckoutElement.click();
		return new checkOutPage(driver);
	}

}
