package lakshitSeth.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lakshitSeth.abstractComponents.AbstractComponents;

public class ordersPage extends AbstractComponents{
	
	WebDriver driver;

	public ordersPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> productNames;
	
	 @FindBy(css=".totalRow button")
	 WebElement CheckoutElement;
	 
	 public boolean verifyProductDisplay(List<String> expectedProducts)
		{
			boolean match = expectedProducts.stream()
				    .allMatch(expectedName -> productNames.stream()
				        .anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(expectedName)));
			return match;
			
		}

}
