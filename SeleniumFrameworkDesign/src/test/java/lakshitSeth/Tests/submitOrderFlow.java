package lakshitSeth.Tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import lakshitSeth.TestComponents.BaseTest;
import lakshitSeth.pageObjects.CartPage;
import lakshitSeth.pageObjects.checkOutPage;
import lakshitSeth.pageObjects.confirmationPage;
import lakshitSeth.pageObjects.ordersPage;
import lakshitSeth.pageObjects.productCatalogue;

public class submitOrderFlow extends BaseTest{
	
	//public String Username = "tester.lakshitseth@gmail.com";
	//public String Password = "Tester@123";
	public String[] productNames = {"ZARA COAT 3", "IPHONE 13 PRO"};
	
	public List<String> expectedProducts = Arrays.asList("ZARA COAT 3", "IPHONE 13 PRO");
	
@Test(dataProvider = "getData" , groups = {"Purchased"})
public void submitOrder(	HashMap<String, String> input) throws IOException {
		
	/*
	 * WebDriverManager.chromedriver().setup(); WebDriver driver = new
	 * ChromeDriver();
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 */	
			
	
	/*
	 * String Username = "tester.lakshitseth@gmail.com"; String Password =
	 * "Tester@123"; String[] productNames = {"ZARA COAT 3", "IPHONE 13 PRO"};
	 */
	 
		productCatalogue pc =lp.loginApplication(input.get("Username") , input.get("Password")); // here data is getting input using hashmap 
		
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
				
		//List<String> expectedProducts = Arrays.asList("ZARA COAT 3", "IPHONE 13 PRO");
		
		//CartPage cp = new CartPage(driver);
		boolean match = cp.verifyProductDisplay(expectedProducts);
		
		System.out.println(match);

		Assert.assertTrue(match, "Some selected products are missing from the cart.");
		
		cp.actionsneeded();
		
		checkOutPage cop = cp.cartCheckout();
		
		//checkOutPage cop = new checkOutPage(driver);
		cop.checkoutpagefunctionality();
		confirmationPage cfp= cop.submittingOrder();
		
		//confirmationPage cfp = new confirmationPage(driver);
		String visibleText = cfp.confirmationPagetext();
		Assert.assertTrue(visibleText.equalsIgnoreCase("Thankyou for the order."));
		
		System.out.println(visibleText);
		
	}

	@Test(dependsOnMethods= {"submitOrder"}, dataProvider = "getData")
	public void  orderHistory(HashMap<String, String> input)
	{		
		productCatalogue pc =lp.loginApplication(input.get("Username") , input.get("Password"));
		ordersPage op = pc.goToOrders();
		Assert.assertTrue(op.verifyProductDisplay(expectedProducts));
		System.out.println("The visibility of Products is ->"+op.verifyProductDisplay(expectedProducts));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		/*
		 * HashMap<String, String> map = new HashMap<>(); map.put("Username",
		 * "tester.lakshitseth@gmail.com") ; map.put("Password", "Tester@123") ;
		 * 
		 * HashMap<String, String> map2 = new HashMap<>(); map2.put("Username",
		 * "yoptester@gmail.com"); map2.put("Password", "Tester@123");
		 */
		
		//This below line of code is same as the above commented hashmap line of code which is refering the Base file of getJasonDataToMap function & reading data from json file instead of reading from here manually.
		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//lakshitSeth//data//purchaseOrderData.json") ;
		return new Object[][]  {{data.get(0)} , {data.get(1)}} ;
	}
	
	
	DataFormatter formatter = new DataFormatter() ; 
	@DataProvider 
	public Object[][] getDataFromExcel() throws IOException
	{
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//lakshitSeth//resources//DemoData.xlsx") ; 					
		XSSFWorkbook wb = new XSSFWorkbook(fis) ; 
		
		XSSFSheet sheet = wb.getSheetAt(0) ; 
		int rowCount = sheet.getPhysicalNumberOfRows() ; 
		XSSFRow row = sheet.getRow(0) ; 
		int colCount = row.getLastCellNum() ; 
		Object  data[][]  =  new Object[rowCount-1][colCount] ; 
		
		for(int i=0 ; i < rowCount -1 ; i++)
		{
				row = sheet.getRow( i+1 ) ; 
				for(int j=0 ; j < colCount -1 ; j++)
				{
						XSSFCell cell =  row.getCell(j) ;
						data[i][j]  =	formatter.formatCellValue(cell) ;   // This will alway parse & format any type( int , double , etc ) of data into string
				}
			
		} 
		
			return data ; 
		
	}

}
