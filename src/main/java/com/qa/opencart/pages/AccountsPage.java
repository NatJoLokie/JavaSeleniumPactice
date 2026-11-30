package com.qa.opencart.pages;


import com.qa.opencart.logger.Log;
import com.qa.opencart.utility.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.util.List;

public class AccountsPage {


    private WebDriver driver;
    private ElementUtil elementUtil;


    // 1. Private By Locators

    private By logOutLink = By.linkText("Logout");
    private By myAccountText = By.linkText("My Account");
    private By searchProduct = By.name("search");
    private By searchIcon = By.cssSelector("div#search button");
    private By accPageHeader = By.cssSelector("h2");

    // 2. Public Page Class Constructors
    public AccountsPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
        String sessionId =
                ((RemoteWebDriver) driver).getSessionId().toString();
        Log.info("Account Page Constructor Session ID: " + sessionId);
    }

    // 3. Public Page Actions/Methods
    public String getAccountPageTitle() {
        String title = elementUtil.waitForTitleEquals("My Account", 5);
//        System.out.println("title is : " + title);
        Log.info("title is : " + title);
        return title;
    }

    public String getAccountPageURL() {
        String url = elementUtil.waitForURLContains("route=account/account", 10);
//        System.out.println("url is :" + url);
        Log.info("url is :" + url);
        return url;
    }

    public boolean isLogoutLinkExists() {
        return elementUtil.waitForElementVisible(logOutLink, 5).isDisplayed();
    }

    public boolean isAccountLinkExists() {
        return elementUtil.waitForElementVisible(myAccountText, 5).isDisplayed();
    }

    public List<String> headerListExists() {
        List<String> elementsTextList = elementUtil.getElementsTextList(accPageHeader);
        return elementsTextList;
    }

    public SearchProductPage doSearchForProduct(String product) {
//        System.out.println("Searching for the product... " + product);
        Log.info("Searching for the product... " + product);

        elementUtil.doSendKeys(searchProduct, product);
        elementUtil.doClick(searchIcon);

        return new SearchProductPage(driver);

    }


}
