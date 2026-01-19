package Awesomecucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;


public class StorePage extends BasePage{
    @FindBy(id = "product_cat") private WebElement categoryDropdown;

    public StorePage(WebDriver driver) {
        super(driver);
    }

    public void addToCart(String productName){
        By addToCartBtn = By.xpath(
                "//a[contains(@aria-label, '" + productName + "')]"
        );
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        By viewCartLink = By.linkText("View cart");
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
    }

    public String selectFromCategoryDropdown(String category) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(categoryDropdown)));
        select.selectByVisibleText(category);
        return select.getFirstSelectedOption().getText();
    }

}
