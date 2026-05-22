
package steps;

import org.junit.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.BaseClass;
import utilities.ExcelUtil;
import utilities.ScreenshotUtil;

public class LoginSteps extends BaseClass {

    LoginPage lp;

    @Given("User launches facebook application")
    public void launchApp() {

        browserSetup();

        lp = new LoginPage(driver);
    }

    @When("User enters username and password")
    public void enterCredentials() throws Exception {

        lp.enterUsername(ExcelUtil.getUsername());

        lp.enterPassword(ExcelUtil.getPassword());
    }

    @When("User clicks login button")
    public void clickLoginButton() {

        lp.clickLogin();
    }

    @Then("User should see facebook home page title")
    public void verifyTitle() throws Exception {

        ScreenshotUtil.capture(driver);

        String actual = driver.getTitle();

        System.out.println(actual);

        Assert.assertTrue(actual.contains("Facebook"));

        driver.quit();
    }
}
