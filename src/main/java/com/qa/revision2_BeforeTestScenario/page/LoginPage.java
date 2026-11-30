package com.qa.revision2_BeforeTestScenario.page;

import com.qa.revision2_BeforeTestScenario.utility.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;
    private ElementUtil elementUtil;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);

    }

    private static final By HEADER_LOGINBOX = By.xpath("//h2[contains(text(),'Returning')]");
    private static final By PARA_LOGINBOX = By.xpath("//h2[contains(text(),'Returning')]/following-sibling::p/strong");

    private static final By LABEL_EMAIL = By.xpath("//input[@id='input-email']/preceding-sibling::label");
    private static final By INPUT_EMAIL = By.id("input-email");

    private static final By LABEL_PASSWORD = By.xpath("//input[@id='input-password']/preceding-sibling::label");
    private static final By INPUT_PASSWORD = By.id("input-password");

    private static final By LINK_FORGOT_PASSWORD = By.xpath("//input[@id='input-password']/following-sibling::a");
    private static final By BTN_LOGIN = By.cssSelector("input.btn.btn-primary");

    public String verifyLoginPageTitle() {
        return elementUtil.waitForTitleContains("Login", 10);
    }

    public String verifyLoginPageUrl() {
        return elementUtil.waitForURLContains("account/login", 3);
    }

    public String verifyLoginPageHeader() {
        return elementUtil.waitForElementVisible(HEADER_LOGINBOX, 3).getText();
    }

    public String verifyLoginPagePara() {
        return elementUtil.waitForElementVisible(PARA_LOGINBOX, 3).getText();
    }

    public String verifyLoginPageEmailLabel() {
        return elementUtil.waitForElementVisible(LABEL_EMAIL, 3).getText();
    }

    public String verifyLoginPagePasswordLabel() {
        return elementUtil.waitForElementVisible(LABEL_PASSWORD, 3).getText();
    }

    public LoginPage enterLoginPageEmail(String email) {
        elementUtil.getElement(INPUT_EMAIL).sendKeys(email);
        return this;
    }

    public LoginPage enterLoginPagePassword(String password) {
        elementUtil.getElement(INPUT_PASSWORD).sendKeys(password);
        return this;
    }

    public String verifyLoginPageForgotPasswordLink() {
        return elementUtil.getElement(LINK_FORGOT_PASSWORD).getText();
    }

    public void clickLoginPageForgotPasswordLink() {
        elementUtil.doClick(LINK_FORGOT_PASSWORD);
    }

    public void clickLoginPageLoginButton() {
        elementUtil.doClick(BTN_LOGIN);
    }

    // Recommended as encapsulation is followed
    public void loginToOpenCartApp(String username, String password) {
        enterLoginPageEmail(username)
                .enterLoginPagePassword(password)
                .clickLoginPageLoginButton();
    }

    // Not Recommended, as redundancy is created
    public void loginToOpenCartApp2(String username, String password) {
        elementUtil.getElement(INPUT_EMAIL).sendKeys(username);
        elementUtil.getElement(INPUT_PASSWORD).sendKeys(password);
        elementUtil.doClick(BTN_LOGIN);
    }


}
