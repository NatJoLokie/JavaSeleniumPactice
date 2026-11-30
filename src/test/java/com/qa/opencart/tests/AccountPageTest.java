package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class AccountPageTest extends BaseTest {

    @BeforeClass
    public void accPageSetUp() {
        accountsPage = loginPage.doLogin(prop.getProperty("userName"), prop.getProperty("password"));
    }

    @Description("Test Account Page title")
    @Test(priority = 1)
    public void accountPageTitleTest() {
        String accountPageTitle = accountsPage.getAccountPageTitle();
        Assert.assertEquals(accountPageTitle, "My Account", "Landed in Account Page");
    }

    @Description("Test Account Page url")
    @Test(priority = 2)
    public void accountPageUrlTest() {
        String accountPageURL = accountsPage.getAccountPageURL();
        Assert.assertTrue(accountPageURL.contains("route=account/account"));
    }

    @Description("Test Account Logout Link")
    @Test(priority = 3)
    public void accountPageLogoutLinkTest() {
        boolean logoutLinkExists = accountsPage.isLogoutLinkExists();
        Assert.assertTrue(logoutLinkExists);
    }

    @Description("Test Account Account Link")
    @Test(priority = 4)
    public void accountPageAccountLinkTest() {
        boolean accountLinkExists = accountsPage.isAccountLinkExists();
        Assert.assertTrue(accountLinkExists);
    }

    @Description("Test Account Header")
    @Test(priority = 5)
    public void accountPageHeaderTest() {
        List<String> headerList = accountsPage.headerListExists();
        System.out.println(headerList);
    }

    @Description("Test Account Product Search")
    @Test(priority = 6)
    public void accountPageSearchTest() {
        accountsPage.doSearchForProduct("Macbook");

    }


}
