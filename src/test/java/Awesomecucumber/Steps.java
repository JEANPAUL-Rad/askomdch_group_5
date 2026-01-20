package Awesomecucumber;
import Awesomecucumber.constants.EndPoint;
import Awesomecucumber.constants.MyConstants;
import Awesomecucumber.domainObjects.BillingDetails;
import Awesomecucumber.domainObjects.Product;
import Awesomecucumber.factory.DriverFactory;
import Awesomecucumber.pages.CartPage;
import Awesomecucumber.pages.Checkoutpage;
import Awesomecucumber.pages.StorePage;
import Awesomecucumber.utils.ConfigLoader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class Steps {
      private WebDriver driver;
      private BillingDetails billingDetails;

        @Given("I'm on the Store page")
        public void i_m_on_the_store_page() {
            driver = DriverFactory.getDriver();
            new StorePage(driver).load(EndPoint.STORE.url);
        }

        @When("I add a {product} to the Cart")
        public void i_add_a_to_the_cart(Product product) {
            new StorePage(driver).addToCart(product.getName());
        }

        @Then("I should see {int} {product} in the Cart")
        public void i_should_see_in_the_cart(Integer quantity, Product product) {
            CartPage cartPage = new CartPage(driver);
            Assert.assertEquals(product.getName(), cartPage.getProductName());
            Assert.assertEquals((int) quantity, Integer.parseInt(cartPage.getProductQuantity()));
        }

    @Given("I'm not a customer")
    public void iMNotACustomer() {
        driver = DriverFactory.getDriver();
        new StorePage(driver).load(MyConstants.STORE);
    }

    @And("my billing details are")
    public void myBillingDetailsAre(BillingDetails billingDetails) {
       this.billingDetails = billingDetails;
    }

    @And("I have product to the cart")
    public void iHaveProductToTheCart() {
        new StorePage(driver).addToCart("Blue Shoes");
    }

    @And("I'm on the checkout page")
    public void iMOnTheCheckoutPage() {
        new CartPage(driver).checkout();
    }

    @When("I provide billing details")
    public void iProvideBillingDetails() {
        Checkoutpage checkoutPage = new Checkoutpage(driver);
        checkoutPage.setBillingDetails(billingDetails);
    }

    @And("I place an order")
    public void iPlaceAnOrder(){
       new Checkoutpage(driver).placeOrder();
    }

    @Then("The order should be placed successfully")
    public void theOrderShouldBePlacedSuccessfully() {
        Assert.assertEquals("Thank you. Your order has been received.",
                new Checkoutpage(driver).getOrderAlertText());
    }
}

