package com.qa.revision.base;

import com.qa.revision.factory.DriverFactory;
import com.qa.revision.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    private DriverFactory driverFactory;
    private Properties properties;

    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driverFactory = new DriverFactory();
        properties = driverFactory.initProperties();
        driver = driverFactory.initDriver(properties);

        driver.manage().window().maximize();
        driver.get(properties.getProperty("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);
        String sessionId = ((RemoteWebDriver) driver)
                .getSessionId()
                .toString();

        System.out.println("Base Test Session ID: " + sessionId);

    }

    @AfterMethod
    public void tearDown() {

    }


}
