package steps;



import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.BaseClass;

public class HomePageSteps extends BaseClass {
	
	 
	    

	    @Then("User should verify facebook page title")
	    public void verifyTitle() {

	        String actualTitle = driver.getTitle();

	        System.out.println(actualTitle);

	        Assert.assertTrue(actualTitle.contains("Facebook"));

	        driver.quit();
	    }
}
