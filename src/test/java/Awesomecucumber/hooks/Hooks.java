package Awesomecucumber.hooks;

import Awesomecucumber.factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver driver;

    @Before
    public void before(){
        driver = DriverFactory.initializeDriver();
//        driver.get("https://askomdch.com/account");
    }

    @After
    public void after(){
        driver.quit();
    }
}
