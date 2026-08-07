package lakshitSeth.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lakshitSeth.abstractComponents.AbstractComponents;

public class confirmationPage extends AbstractComponents{

	WebDriver driver;
	
	public confirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".hero-primary")
	WebElement confirmationText;
	
	public String confirmationPagetext()
	{
		return confirmationText.getText();
		
	}
	
	//driver.findElement(By.cssSelector(".hero-primary")).getText()

}
