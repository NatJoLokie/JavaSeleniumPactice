package com.qa.opencart.learntests;

import com.java.concepts.exceptionHandling.MyException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;

    @Parameters({"url", "browser", "headless"})
    @BeforeTest
    public void setUp(String url, String browserName, String headless) {

        switch (browserName.toLowerCase().trim()) {
            case "chrome":
                ChromeOptions co = new ChromeOptions();
                if (Boolean.parseBoolean(headless)) {
                    co.addArguments("--headless");
                }
                driver = new ChromeDriver(co);
                break;
            case "firefox":
                FirefoxOptions fo = new FirefoxOptions();
                if (Boolean.parseBoolean(headless)) {
                    fo.addArguments("--headless");
                }
                driver = new FirefoxDriver(fo);
                break;
            case "edge":
                EdgeOptions eo = new EdgeOptions();
                if (Boolean.parseBoolean(headless)) {
                    eo.addArguments("--headless");
                }
                driver = new EdgeDriver(eo);
                break;
            default:
                throw new MyException("Browser not found");
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(url);

    }
//    @BeforeTest
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.get("https://www.google.com");
//        driver.manage().window().maximize();
//        driver.manage().deleteAllCookies();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }

    @AfterTest
    public void tearDown() {
        driver.close();
    }


}
