package Awesomecucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage{
    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "username") private WebElement loginUsernameField;
    @FindBy(id = "password") private WebElement loginPasswordField;
    @FindBy(name = "login") private WebElement loginButton;

    @FindBy(id = "reg_username") private WebElement registerUsernameField;
    @FindBy(id = "reg_email") private WebElement registerEmailField;
    @FindBy(id = "reg_password") private WebElement registerPasswordField;
    @FindBy(name = "register") private WebElement registerButton;
    @FindBy(linkText = "Dashboard" ) private WebElement dashboard;
    @FindBy(xpath = "//p[contains(text(),'Hello')]") private WebElement welcomeMessage;
    @FindBy(xpath = "//ul[contains(@class,'woocommerce-error')]//li") private WebElement errorMessage;


    public void enterLoginUsername(String username){
        WebElement e = wait.until(ExpectedConditions.visibilityOf(loginUsernameField));
        e.clear();
        e.sendKeys(username);
    }

    public void enterLoginPassword(String password){
        WebElement e = wait.until(ExpectedConditions.visibilityOf(loginPasswordField));
        e.clear();
        e.sendKeys(password);
    }

    public void login(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }




    public void enterUsername(String username) {
        if (username == null || username.isBlank()) return;
        wait.until(ExpectedConditions.visibilityOf(registerUsernameField))
                .sendKeys(username);
    }

    public void enterEmail(String email) {
        if (email == null || email.isBlank()) return;
        wait.until(ExpectedConditions.visibilityOf(registerEmailField))
                .sendKeys(email);
    }

    public void enterPassword(String password) {
        if (password == null || password.isBlank()) return;
        wait.until(ExpectedConditions.visibilityOf(registerPasswordField))
                .sendKeys(password);
    }


    public void register(){
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    public String getDashboardTextAlert(){
        return wait.until(ExpectedConditions.visibilityOf(dashboard)).getText();
    }

    public String getWelcomeMessage(){
        return wait.until(ExpectedConditions.visibilityOf(welcomeMessage)).getText();
    }

    public String getErrorMessage(){
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
}
