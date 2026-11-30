package com.qa.opencart.base;

import com.qa.opencart.logger.Log;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.*;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.util.Properties;

public class BaseTest {

    WebDriver driver;
    private DriverFactory df;
    protected Properties prop;

    protected SoftAssert softAssert;
    protected LoginPage loginPage;
    protected AccountsPage accountsPage;
    protected SearchProductPage searchProductPage;
    protected ProductInfoPage productInfoPage;
    protected ShoppingCartPage shoppingCartPage;
    protected RegistrationPage registrationPage;

    @Description("Starting web browser {0}...")
    @Parameters({"browser"})
    @BeforeTest
    public void setUp(@Optional("chrome") String browserName) {
//        System.out.println("Base Test");
        Log.info("Base Test");
        df = new DriverFactory();
        prop = df.initProp();
//        driver = df.initDriver("chrome");
        if ("browserName" != null) {
            prop.setProperty("browser", browserName);
        }
        driver = df.initDriver(prop);
        softAssert = new SoftAssert();
        String sessionId = ((RemoteWebDriver) driver).getSessionId().toString();
        Log.info("Session ID: " + sessionId);

        loginPage = new LoginPage(driver);

    }

    @AfterTest
    public void tearDown() {
//        driver.quit();
    }

}
