package lakshitSeth.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import lakshitSeth.pageObjects.landingPage;

public class BaseTest {
	
						public WebDriver driver ;
						public landingPage lp ;
	
			public WebDriver initializeDriver() throws IOException
			{
				
				Properties prop = new Properties();
				FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//lakshitSeth//resources//GlobalData.properties");
				prop.load(fis);
				String browserName = prop.getProperty("browser");
				
				if(browserName.equalsIgnoreCase("chrome"))
				{
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver() ;
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)) ;	
				driver.manage().window().maximize();
				}
				
				else if(browserName.equalsIgnoreCase("edge"))
				{
					WebDriverManager.edgedriver().setup();
					driver = new EdgeDriver();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)) ;	
					driver.manage().window().maximize();
				}
				
				else if(browserName.equalsIgnoreCase("firefox"))
				{
					WebDriverManager.firefoxdriver().setup();
					driver = new FirefoxDriver();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
					driver.manage().window().maximize();
				}
				
				return driver;
				
			}
			
			public List<HashMap<String,String>> getJsonDataToMap(String FilePath) throws IOException
			{
				//read files & convert that into string variables 
				String jsonContent =  FileUtils.readFileToString(new File(FilePath) , StandardCharsets.UTF_8) ;
				//Here standard Charsets are used for defining the encoding format. Means in which format the json file or any file  will be read
				
				//Convert String data to hashmap (jackson databind dependency needs to be added to the pom.xml file)
				ObjectMapper mapper = new ObjectMapper();
				List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
				
				return data ;
				
			}
			
			public static String getScreenshot(String testCaseName , WebDriver driver) throws IOException
			{
				// First casting driver to screenshot mode so that driver can take screenshot.
				TakesScreenshot ts = (TakesScreenshot) driver ; 
				File source = ts.getScreenshotAs(OutputType.FILE) ;
				
				// Now as the driver took screenshot in above step , then we have to store it in somewhere as below mentioned way in a path
				File scrnsht = new File (System.getProperty("user.dir") + "//reports//"+  testCaseName + ".png") ;
				FileUtils.copyFile(source, scrnsht);
				
				return  testCaseName + ".png" ;
				
			}
			
			
			@BeforeMethod (alwaysRun= true)
			public landingPage launchApplication() throws IOException
			{
				   driver = initializeDriver();
				   lp = new landingPage(driver);
					lp.goTo();
					
					return lp;
			}
			
			@AfterMethod (alwaysRun= true)
			public void tearDown()
			{
				driver.close();			}

}
