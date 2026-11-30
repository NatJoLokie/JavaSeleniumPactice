package com.qa.opencart.factory;

import com.qa.opencart.logger.Log;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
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

        switch (browserName.toLowerCase().trim()) {
            case "chrome":
//                driver = new ChromeDriver(optionsManager.getChromeOptions());
                tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));
                break;
            case "firefox":
//                driver = new FirefoxDriver(optionsManager.getFirefoxOptions());
                tlDriver.set(new FirefoxDriver(optionsManager.getFirefoxOptions()));
                break;
            case "edge":
//                driver = new EdgeDriver(optionsManager.getEdgeOptions());
                tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
                break;
            default:
//                driver = new ChromeDriver(optionsManager.getChromeOptions());
//                System.out.println("!!! *** Executing Suite with default Browser *** !!!");
                Log.error("!!! *** PLEASE PASS THE CORRECT BROWSER NAME *** !!!" + browserName);
//                break;
        }
        getDriver().manage().window().maximize();
        getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return getDriver();
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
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