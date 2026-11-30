package com.qa.revision2_BeforeTestScenario.base;

import com.qa.revision2_BeforeTestScenario.factory.DriverFactory;
import com.qa.revision2_BeforeTestScenario.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;

import java.util.Properties;

public class BaseTest {

    private DriverFactory driverFactory;
    private Properties properties;
    private WebDriver driver;
    protected LoginPage loginPage;

    @BeforeTest
    public void setUp() {
        driverFactory = new DriverFactory();
        properties = driverFactory.initProperties();
        driver = driverFactory.initDriver(properties);

        driver.manage().window().maximize();
        driver.get(properties.getProperty("url"));
        loginPage = new LoginPage(driver);

    }


}
