package com.qa.revision2_BeforeTestScenario.test;

import com.qa.revision2_BeforeTestScenario.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Recommended Approach as tests UI flow separately
    @Test
    public void testLoginBoxUIContents() {
        // SoftAssert to be used
        String loginPageTitle = loginPage.verifyLoginPageTitle();
        Assert.assertEquals(loginPageTitle, "Account Login");

        String loginPageUrl = loginPage.verifyLoginPageUrl();
        Assert.assertEquals(loginPageUrl, "https://naveenautomationlabs.com/opencart/index.php?route=account/login");

        String loginPageHeader = loginPage.verifyLoginPageHeader();
        Assert.assertEquals(loginPageHeader, "Returning Customer");

        String loginPagePara = loginPage.verifyLoginPagePara();
        Assert.assertEquals(loginPagePara, "I am a returning customer");

        String emailLabel = loginPage.verifyLoginPageEmailLabel();
        Assert.assertEquals(emailLabel, "E-Mail Address");

        String passwordLabel = loginPage.verifyLoginPagePasswordLabel();
        Assert.assertEquals(passwordLabel, "Password");

        String forgotPasswordLink = loginPage.verifyLoginPageForgotPasswordLink();
        Assert.assertEquals(forgotPasswordLink, "Forgotten Password");
    }

    // Recommended Approach as tests business functional flow separately
    @Test
    public void testLoginAction3() {
        //Arrange-> Act-> Assert
        //Arrange-LoginPage
        //Act
        loginPage.loginToOpenCartApp("Test", "Test@123");
        //Assert Use SoftAssertion
        // To be implemented
    }

    //Not Recommended to Test both UI and functional actions in a single test
    @Test
    public void testLoginAction1() {

        String loginPageTitle = loginPage.verifyLoginPageTitle();
        Assert.assertEquals(loginPageTitle, "Account Login");

        String loginPageUrl = loginPage.verifyLoginPageUrl();
        Assert.assertEquals(loginPageUrl, "https://naveenautomationlabs.com/opencart/index.php?route=account/login");

        String loginPageHeader = loginPage.verifyLoginPageHeader();
        Assert.assertEquals(loginPageHeader, "Returning Customer");

        String loginPagePara = loginPage.verifyLoginPagePara();
        Assert.assertEquals(loginPagePara, "I am a returning customer");

        String emailLabel = loginPage.verifyLoginPageEmailLabel();
        Assert.assertEquals(emailLabel, "E-Mail Address");

        String passwordLabel = loginPage.verifyLoginPagePasswordLabel();
        Assert.assertEquals(passwordLabel, "Password");

        String forgotPasswordLink = loginPage.verifyLoginPageForgotPasswordLink();
        Assert.assertEquals(forgotPasswordLink, "Forgotten Password");

        loginPage.loginToOpenCartApp("Test", "Test@123");


    }

    //Not Recommended as internal implementation is getting revealed
    @Test
    public void testLoginAction2() {
        loginPage.enterLoginPageEmail("Test");
        loginPage.enterLoginPagePassword("Test@123");
        loginPage.clickLoginPageLoginButton();
    }


}
