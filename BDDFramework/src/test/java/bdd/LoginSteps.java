package bdd;

import com.BaseClass;
import com.ConfigReader;
import org.testng.Assert;
import io.cucumber.java.en.*;

public class LoginSteps extends BaseClass {
    LoginPage login;
    HomePage home;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        driver.get(ConfigReader.get("url"));
        login = new LoginPage(driver);
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_credentials(String uname, String pass) {
        login.enterUsername(uname);
        login.enterPassword(pass);
    }

    @And("Clicks on login button")
    public void clicks_on_login_button() {
        login.clickLogin();
    }

    @Then("User should see success message")
    public void user_should_see_success_message() {
        home = new HomePage(driver);
        Assert.assertTrue(home.isLoginMessageDisplayed(), "Login success message not displayed!");
    }

    @And("User logs out from application")
    public void user_logs_out() {
        home.clickLogout();
    }
}
