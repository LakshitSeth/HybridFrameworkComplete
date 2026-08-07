package lakshitSeth.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lakshitSeth.abstractComponents.AbstractComponents;

public class checkOutPage extends AbstractComponents {

	WebDriver driver;
	
	public checkOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this); // important for creating the pagefactory & using @FindBy
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement SelectCountry;
	
	@FindBy(xpath="//span[text()=' India']")
	WebElement IndiaSelect;
	
	@FindBy(css=".btnn.action__submit.ng-star-inserted")
	WebElement PlaceOrder;
	
	public void checkoutpagefunctionality()
	{
		Actions a = new Actions(driver);
		a.sendKeys(SelectCountry, "india").build().perform();
		IndiaSelect.click();
		
	}
	
	public confirmationPage submittingOrder()
	{
		PlaceOrder.click();
		return new confirmationPage(driver);
	}

}
