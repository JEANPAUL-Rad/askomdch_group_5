package Awesomecucumber.pages;

import Awesomecucumber.domainObjects.BillingDetails;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class Checkoutpage extends BasePage{

    public Checkoutpage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "billing_first_name") private WebElement billingFirstNameFld;
    @FindBy(id = "billing_last_name") private WebElement billingLastNameFld;
    @FindBy(id = "billing_address_1") private WebElement billingAddressOneFld;
    @FindBy(id = "billing_city") private WebElement billingCityFld;
    @FindBy(id = "billing_state") private WebElement billingStateDropDown;
    @FindBy(id = "billing_postcode") private WebElement billingZipFld;
    @FindBy(id = "billing_email") private WebElement billingEmailFld;
    @FindBy(id = "place_order") private WebElement placeOrderBtn;
    @FindBy(css = ".woocommerce-notice") private WebElement orderAlertText;

    public Checkoutpage enterBillingFirstName(String billingFirstName){
       WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingFirstNameFld));
       e.clear();
       e.sendKeys(billingFirstName);
       return this;
    }

    public Checkoutpage enterBillingLastName(String billingLastName){
        WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingLastNameFld));
        e.clear();
        e.sendKeys(billingLastName);
        return this;
    }

    public Checkoutpage enterBillingAddressOne(String billingAddressOne){
        WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingAddressOneFld));
        e.clear();
        e.sendKeys(billingAddressOne);
        return this;
    }

    public Checkoutpage enterBillingCity(String billingCity){
        WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingCityFld));
        e.clear();
        e.sendKeys(billingCity);
        return this;
    }

    public Checkoutpage selectBillingState(String billingState){
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(billingStateDropDown)));
        select.selectByVisibleText(billingState);
        return this;
    }

    public Checkoutpage enterBillingZip(String billingZip){
        WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingZipFld));
        e.clear();
        e.sendKeys(billingZip);
        return this;
    }

    public Checkoutpage enterBillingEmail(String billingEmail){
        WebElement e =  wait.until(ExpectedConditions.visibilityOf(billingEmailFld));
        e.clear();
        e.sendKeys(billingEmail);
        return this;
    }

    public Checkoutpage setBillingDetails(BillingDetails billingDetails){
        return enterBillingFirstName(billingDetails.getBillingFirstName()).
               enterBillingLastName(billingDetails.getBillingFirstName()).
               enterBillingAddressOne(billingDetails.getBilliAddressOne()).
               enterBillingCity(billingDetails.getBillingCity()).
               selectBillingState(billingDetails.getBillingStateName()).
               enterBillingZip(billingDetails.getBillingZip()).
               enterBillingEmail(billingDetails.getBillingEmail());
    }

    public void placeOrder(){
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }

    public String getOrderAlertText(){
        return wait.until(ExpectedConditions.visibilityOf(orderAlertText)).getText();
    }
}
