package com.qa.opencart.tests;

import com.qa.opencart.Constants.AppConstants;
import com.qa.opencart.Constants.Errors;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.pages.AccountsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Open Cart Login Epic")
@Story("US01: Design open cart login page")
public class LoginPageTest extends BaseTest {

    @Description("Test Login Page Title")
    @Test(priority = 1)
    public void loginPageTitleTest() {
        String loginPageTitle = loginPage.getLoginPageTitle();
        Assert.assertEquals(loginPageTitle, AppConstants.LOGIN_PAGE_TITLE, Errors.TITLE_NOT_FOUND);
    }

    @Description("Test Login Page URL")
    @Test(priority = 2)
    public void loginPageUrlTest() {
        String loginPageURL = loginPage.getLoginPageURL();
        Assert.assertTrue(loginPageURL.contains(AppConstants.LOGIN_PAGE_URL_FRACTION), Errors.URL_NOT_FOUND);
    }

    @Description("Test Login Page Forgot Password link")
    @Test(priority = 3)
    public void forgotPasswordLinkTest() {
        boolean forgotPwdLinkExists = loginPage.isForgotPwdLinkExists();
        Assert.assertTrue(forgotPwdLinkExists, Errors.URL_NOT_FOUND);

    }

    @Description("Test Login Page Login Action")
    @Test(priority = 4)
    public void loginTest() {
        accountsPage = loginPage.doLogin(prop.getProperty("userName"), prop.getProperty("password"));
        Assert.assertEquals(accountsPage.getAccountPageTitle(), AppConstants.ACCOUNTS_PAGE_TITLE, Errors.TITLE_NOT_FOUND);
    }
}
