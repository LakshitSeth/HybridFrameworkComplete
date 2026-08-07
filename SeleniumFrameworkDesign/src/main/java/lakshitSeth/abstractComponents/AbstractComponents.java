package lakshitSeth.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import lakshitSeth.pageObjects.CartPage;
import lakshitSeth.pageObjects.ordersPage;

public class AbstractComponents {
	
	WebDriver driver;

	public AbstractComponents(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);   
		
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement CartHeader;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement ordersHyperlink;

	public void waitForElementToAppear(By finding) {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 wait.until(ExpectedConditions.visibilityOfElementLocated(finding));
		// wait.until(ExpectedConditions.visibilityOf(totalItems));

	}
	
	public CartPage goToCart()
	{
		CartHeader.click();
		return  new CartPage(driver);
	}
	
	public void waitForElementToDissappear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public void waitForWebElementToAppear(WebElement find) {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 wait.until(ExpectedConditions.visibilityOf(find));

	}
	
	public ordersPage goToOrders()
	{
		ordersHyperlink.click();
		return  new ordersPage(driver);
		
	}
	
}
