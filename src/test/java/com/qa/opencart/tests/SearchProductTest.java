package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchProductTest extends BaseTest {

    @BeforeClass
    public void searchProductSetUp() {
        accountsPage = loginPage.doLogin(prop.getProperty("userName"), prop.getProperty("password"));
    }

    @Description("Test Product Result")
    @Test
    public void searchProductResultTest() {
        searchProductPage = accountsPage.doSearchForProduct("Macbook");
        int macBookCount = searchProductPage.searchProductCount();
        Assert.assertEquals(macBookCount, 3);
    }
}
