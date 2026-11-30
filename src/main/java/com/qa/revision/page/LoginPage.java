package com.qa.revision.page;

import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.utility.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final ElementUtil elementUtil;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        String sessionId = ((RemoteWebDriver) driver)
                .getSessionId()
                .toString();

        System.out.println("Login Page Session ID: " + sessionId);
        elementUtil = new ElementUtil(driver);
    }

    private final By in_email = By.id("input-email");
    private final By in_password = By.id("input-password");
    private final By btn_login = By.xpath("//input[@value='Login']");
    private By a_forgotPassword = By.linkText("Forgotten Password");
    private By registerLink = By.linkText("Register");


    public String getLoginPageTitle() {

        String title = elementUtil.waitForTitleEquals("Account Login", 7);
//        String title = driver.getTitle();
        System.out.println("title is : " + title);
        return title;
    }

    public AccountsPage doLogin(String userName, String password) {
        System.out.println("User credentials are : " + userName + " : " + password);
//        driver.findElement(in_email).sendKeys(userName);
//        driver.findElement(in_password).sendKeys(password);
//        driver.findElement(btn_login).click();
        elementUtil.doSendKeys(in_email, userName);
        elementUtil.doSendKeys(in_password, password);
        elementUtil.doClick(btn_login);

//        return driver.getTitle();
//         elementUtil.doGetTitle();

        elementUtil.waitForTitleContains("My Account", 7);

        return new AccountsPage(driver);
    }

}
