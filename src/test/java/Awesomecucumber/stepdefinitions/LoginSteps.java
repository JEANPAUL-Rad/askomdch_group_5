package Awesomecucumber.stepdefinitions;

import Awesomecucumber.factory.DriverFactory;
import Awesomecucumber.pages.AccountPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    private AccountPage accountPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        WebDriver driver = DriverFactory.getDriver();
        accountPage = new AccountPage(driver);
        accountPage.load("https://askomdch.com/account");
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        accountPage.enterLoginUsername(username);
        accountPage.enterLoginPassword(password);
        accountPage.login();
    }

    @Then("I should be redirected to the dashboard page")
    public void i_should_be_redirected_to_the_dashboard_page() {
        String dashboard = accountPage.getDashboardTextAlert();
        Assert.assertEquals(dashboard,"Dashboard");
    }
}


