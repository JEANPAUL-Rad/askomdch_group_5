package Awesomecucumber.stepdefinitions;

import Awesomecucumber.factory.DriverFactory;
import Awesomecucumber.pages.StorePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class FilteringSteps {
    private WebDriver driver;

    @When("I filter product by category {string}")
    public void i_filter_product_by_category(String category) {
        StorePage storePage = new StorePage(DriverFactory.getDriver());
        storePage.selectFromCategoryDropdown(category);
    }

    @Then("I should only see product {string} filtered")
    public void iShouldOnlySeeProductFiltered(String category) {
        StorePage storePage = new StorePage(driver);
        String selectedCategory = storePage.selectFromCategoryDropdown(category);
        Assert.assertEquals(selectedCategory, category);
    }
}
