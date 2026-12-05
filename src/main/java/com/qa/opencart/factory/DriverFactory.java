package com.qa.opencart.factory;

import com.qa.opencart.exceptions.BrowserException;
import com.qa.opencart.logger.Log;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    protected WebDriver driver;
    private Properties prop;
    private OptionsManager optionsManager;

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

//    public static String getScreenshot(String methodName) {
//
//    }

    //    public WebDriver initDriver(String browserName) {
    public WebDriver initDriver(Properties prop) {

        String browserName = prop.getProperty("browser");
        System.out.println(browserName);
        Log.info("Launching browser with " + browserName);
        optionsManager = new OptionsManager(prop);

        switch (browserName.trim().toLowerCase()) {
            case "chrome":
                if (Boolean.parseBoolean(prop.getProperty("remote"))) {
                    // remote - grid execution:
                    init_remoteDriver("chrome");
                } else {
                    // run it on local:
                    tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));
                }
                break;
            case "firefox":
                if (Boolean.parseBoolean(prop.getProperty("remote"))) {
                    // remote - grid execution:
                    init_remoteDriver("firefox");
                } else {
                    tlDriver.set(new FirefoxDriver(optionsManager.getFirefoxOptions()));
                }
                break;
            case "edge":
                if (Boolean.parseBoolean(prop.getProperty("remote"))) {
                    // remote - grid execution:
                    init_remoteDriver("edge");
                } else {
                    tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
                }
                break;
            case "safari":
                tlDriver.set(new SafariDriver());
                break;
            default:
                // System.out.println("plz pass the right browser...." + browserName);
                Log.error("plz pass the right browser...." + browserName);
                throw new BrowserException("NO BROWSER FOUND..." + browserName);
        }
        
        getDriver().manage().window().maximize();
        getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return getDriver();
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    private void init_remoteDriver(String browserName) {

        System.out.println("Running tests on Remote GRID on browser: " + browserName);

        try {
            switch (browserName.toLowerCase().trim()) {
                case "chrome":
                    tlDriver.set(
                            new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getChromeOptions()));
                    break;
                case "firefox":
                    tlDriver.set(
                            new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getFirefoxOptions()));
                    break;
                case "edge":
                    tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getEdgeOptions()));
                    break;
                default:
                    System.out.println("plz pass thr right supported browser on GRID....");
                    break;
            }

        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

    }


    public Properties initProps() {
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("./src/test/resources/Config/config.properties");
            prop.load(fis);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }

    public Properties initProp() {
//        ENV NAME  : QA, SIT, UAT, PROD, STAGE, DEV
//        Maven CMD : mvn clean install -Denv="qa" // -D -> command line environment variable

        prop = new Properties();
        FileInputStream fileInputStream = null;
        String testEnvName = System.getProperty("env");
//        System.out.println("The Environment for Testing is ... " + testEnvName);
        Log.info("The Environment is ... " + testEnvName);
        try {
            if (testEnvName != null) {
                fileInputStream = new FileInputStream("./src/test/resources/Config/config." + testEnvName + ".properties");
            } else {
//                System.out.println("Environment Variable not defined, Hence executing with DEFAULT ENV");
                Log.warn("Environment Variable not defined, Hence executing with DEFAULT ENV");
                fileInputStream = new FileInputStream("./src/test/resources/Config/config.qa.properties");
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        try {
            prop.load(fileInputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }

    public static String getScreenshot(String methodName) {
        File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);// temp directory
        String path = System.getProperty("user.dir") + "/screenshot/" + methodName + "_" + System.currentTimeMillis()
                + ".png";

        File destination = new File(path);

        try {
            FileHandler.copy(srcFile, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }


}