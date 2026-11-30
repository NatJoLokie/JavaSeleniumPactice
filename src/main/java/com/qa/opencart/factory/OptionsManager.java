package com.qa.opencart.factory;

import com.qa.opencart.logger.Log;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Properties;

public class OptionsManager {

    private Properties properties;

    private ChromeOptions chromeOptions;
    private FirefoxOptions firefoxOptions;
    private EdgeOptions edgeOptions;

    public OptionsManager(Properties properties) {
        this.properties = properties;
    }

    public ChromeOptions getChromeOptions() {
        chromeOptions = new ChromeOptions();
        if (Boolean.parseBoolean(properties.getProperty("headless").trim())) {
            chromeOptions.addArguments("--headless");
            Log.info("Running Chrome in headless mode");
        }
        if (Boolean.parseBoolean(properties.getProperty("incognito").trim())) {
            chromeOptions.addArguments("--incognito");
            Log.info("Running Chrome in incognito mode");
        }
        return chromeOptions;
    }

    public FirefoxOptions getFirefoxOptions() {
        firefoxOptions = new FirefoxOptions();
        if (Boolean.parseBoolean(properties.getProperty("headless").trim())) {
            firefoxOptions.addArguments("--headless");
            Log.info("Running Firefox in headless mode");
        }
        if (Boolean.parseBoolean(properties.getProperty("incognito").trim())) {
            firefoxOptions.addArguments("--inprivate");
            Log.info("Running Firefox in private/incognito mode");
        }
        return firefoxOptions;
    }

    public EdgeOptions getEdgeOptions() {
        edgeOptions = new EdgeOptions();
        if (Boolean.parseBoolean(properties.getProperty("headless").trim())) {
            edgeOptions.addArguments("--headless");
            Log.info("Running Edge in headless mode");
        }
        if (Boolean.parseBoolean(properties.getProperty("incognito").trim())) {
            edgeOptions.addArguments("--incognito");
            Log.info("Running Edge in incognito mode");
        }
        return edgeOptions;
    }


}
