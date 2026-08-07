package lakshitSeth.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lakshitSeth.abstractComponents.AbstractComponents;

public class productCatalogue extends AbstractComponents{
	
	WebDriver driver;

	public productCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this); // important for creating the pagefactory & using @FindBy
	}

	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	
	@FindBy(css=".mb-3")
	List<WebElement> products;	
	By productBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastContainer = By.cssSelector("#toast-container");
	//By animating = By.cssSelector(".ng-animating");
	
	@FindBy(css=".ng-animating")
	WebElement animating;	
	
	public  List<WebElement> getProductList()
	{
		waitForElementToAppear(productBy);
		return products;
	}
	
	public WebElement getProductByName(String prodName)
	{
		WebElement prod = products.stream()
		        .filter(product -> product.findElement(By.cssSelector("b")).getText().equals(prodName))
		        .findFirst()
		        .orElse(null);
		
		return prod;
	}
	
	public void addProductToCart(String prodName)
	{
		WebElement prod= getProductByName(prodName);
		prod.findElement(addToCart).click();
	}
	
	public void waitingNeeded()
	{
		waitForElementToAppear(toastContainer);
		waitForElementToDissappear(animating);
	}

}
