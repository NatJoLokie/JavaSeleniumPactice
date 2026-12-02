package com.qa.opencart.pages;

import com.qa.opencart.utility.ElementUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class RegistrationPage {
    private WebDriver driver;
    private ElementUtil elementUtil;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    private By firstNameInput = By.id("input-firstname");
    private By lastNameInput = By.id("input-lastname");
    private By emailInput = By.id("input-email");
    private By telephoneInput = By.id("input-telephone");
    private By passwordInput = By.id("input-password");
    private By confirmPasswordInput = By.id("input-confirm");
    private By subscribeYesRadio = By.xpath("//label[@class='radio-inline']//input[@type='radio' and @value = '1']");
    private By subscribeNoRadio = By.xpath("//label[@class='radio-inline']//input[@type='radio' and @value = '0']");
    private By agreeCheckBox = By.name("agree");
    private By continueButton = By.xpath("//input[@type='submit' and @value='Continue']");
    private By successMessageHeader = By.cssSelector("div#content h1");
    private By logoutLink = By.linkText("Logout");
    private By registerLink = By.linkText("Register");

    @Step("User Registration with {0}, {1}, {2}, {3}, {4}, {5}")
    public boolean accountRegistration(String firstName, String lastName, String email,
                                       String telephone, String password, String subscribe) {

        elementUtil.waitForElementVisible(firstNameInput, 10).clear();

        elementUtil.doSendKeys(firstNameInput, firstName);
        elementUtil.doSendKeys(lastNameInput, lastName);
        elementUtil.doSendKeys(emailInput, email);
        elementUtil.doSendKeys(telephoneInput, telephone);
        elementUtil.doSendKeys(passwordInput, password);
        elementUtil.doSendKeys(confirmPasswordInput, password);
        if (subscribe.equalsIgnoreCase("yes")) {
            elementUtil.doClick(subscribeYesRadio);
        } else {
            elementUtil.doClick(subscribeNoRadio);
        }
        elementUtil.doClick(agreeCheckBox);
//        elementUtil.doClick(continueButton);
//        elementUtil.doClick(continueButton);

        String registrationSuccessMessageHeader = elementUtil.waitForElementVisible(successMessageHeader, 7).getText();
        if (registrationSuccessMessageHeader.equals("Your Account Has Been Created!")) {
            elementUtil.doClick(logoutLink);
            elementUtil.doClick(registerLink);
            return true;
        }
        return false;
    }

}
