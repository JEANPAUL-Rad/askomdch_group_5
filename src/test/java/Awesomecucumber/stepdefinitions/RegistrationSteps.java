package Awesomecucumber.stepdefinitions;
import Awesomecucumber.constants.EndPoint;
import Awesomecucumber.factory.DriverFactory;
import Awesomecucumber.pages.AccountPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


import static org.testng.Assert.*;

public class RegistrationSteps {
    private WebDriver driver;

    @Given("I am on the registration page")
    public void i_am_on_the_registration_page() {
        driver = DriverFactory.getDriver();
        new AccountPage(driver).load(EndPoint.ACCOUNT.url);
    }

    @When("I register with username {string}, email {string} and password {string}")
    public void iRegisterWithUsernameEmailAndPassword(String username, String email, String password) {
        AccountPage accountPage = new AccountPage(driver);
        accountPage.enterUsername(username);
        accountPage.enterEmail(email);
        accountPage.enterPassword(password);
        accountPage.register();
    }

    @Then("I should be redirected to the Account page")
    public void iShouldBeRedirectedToTheAccountPage() {
        assertEquals(new AccountPage(driver).getDashboardTextAlert(), "Dashboard");
    }

    @And("I should see a welcome message with {string}")
    public void iShouldSeeAWelcomeMessageWith(String username) {
        Assert.assertEquals(new AccountPage(driver).getWelcomeMessage(),"Hello " + username);
    }

    @When("I register with invalid {string}, {string} and {string}")
    public void iRegisterWithInvalidAnd(String username, String email, String password) {
        AccountPage accountPage = new AccountPage(driver);
        accountPage.enterUsername(username);
        accountPage.enterEmail(email);
        accountPage.enterPassword(password);
        accountPage.register();
    }

    @Then("The appropriate error message should display {string}")
    public void theAppropriateErrorMessageShouldDisplay(String error) {
        String  errorMsg = new AccountPage(driver).getErrorMessage();
        Assert.assertEquals(errorMsg.replaceAll("\\s+", " ").trim(), error.trim(), "Incorrect error message");
    }
}
