package com.qa.opencart.pages;


import com.qa.opencart.logger.Log;
import com.qa.opencart.utility.ElementUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LoginPage {


    private WebDriver driver;
    private ElementUtil elementUtil;


    // 1. Private By Locators
    private By in_email = By.id("input-email");
    private By in_password = By.id("input-password");
    private By btn_login = By.xpath("//input[@value='Login']");
    private By a_forgotPassword = By.linkText("Forgotten Password");
    private By registerLink = By.linkText("Register");

    // 2. Public Page Class Constructors
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
        String sessionId =
                ((RemoteWebDriver) driver).getSessionId().toString();
        Log.info("Login Page Constructor Session ID: " + sessionId);
    }

    // 3. Public Page Actions/Methods
    @Step("Get Login Page Title")
    public String getLoginPageTitle() {

        String title = elementUtil.waitForTitleEquals("Account Login", 15);
//        String title = driver.getTitle();
//        System.out.println("title is : " + title);
        Log.info("title is : " + title);
        return title;
    }


    public String getLoginPageURL() {
        String url = elementUtil.waitForURLContains("route=account/login", 15);
//        String url = driver.getCurrentUrl();
//        System.out.println("url is :" + url);
        Log.info("url is :" + url);
        return url;
    }

    public boolean isForgotPwdLinkExists() {
        return elementUtil.isElementDisplayed(a_forgotPassword);
//        return driver.findElement(a_forgotPassword).isDisplayed();
    }

    public AccountsPage doLogin(String userName, String password) {
//        System.out.println("User credentials are : " + userName + " : " + password);
        Log.info("User credentials are : " + userName + " : " + password);
//        driver.findElement(in_email).sendKeys(userName);
//        driver.findElement(in_password).sendKeys(password);
//        driver.findElement(btn_login).click();
        elementUtil.doSendKeys(in_email, userName);
        elementUtil.doSendKeys(in_password, password);
        elementUtil.doClick(btn_login);

        elementUtil.waitForTitleContains("My Account", 7);

        return new AccountsPage(driver);
    }


    public RegistrationPage navigateToRegistrationPage() {
        elementUtil.waitForElementVisible(registerLink, 10).click();
        return new RegistrationPage(driver);

    }

}
