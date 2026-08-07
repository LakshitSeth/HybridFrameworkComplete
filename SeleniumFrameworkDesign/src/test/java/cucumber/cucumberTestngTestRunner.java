package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/cucumber" ,  glue = "lakshitSeth.stepDefinitions"  , monochrome = true , plugin = {"html:target/cucumber.html"})
public class cucumberTestngTestRunner extends AbstractTestNGCucumberTests {
				

}
