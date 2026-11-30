package com.qa.revision.test;

import com.qa.revision.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginPageTitleTest() {

        String loginPageTitle = loginPage.getLoginPageTitle();

        Assert.assertEquals(loginPageTitle, "Account Login");

    }

    @Test
    public void loginWithCredentialsTest(){
        loginPage.doLogin("userName","Test@123");
    }

}
