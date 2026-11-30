package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.pages.RegistrationPage;
import com.qa.opencart.utility.ExcelReader;
import io.qameta.allure.Description;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @BeforeClass
    public void registrationPageSetUp() {
        registrationPage = loginPage.navigateToRegistrationPage();

    }

    @DataProvider
    public Object[][] getUserRegistrationTestData() {
        return new Object[][]{
                {"test", "one", "one@test.com", "07845376541", "Test1@113", "yes"},
                {"test", "two", "two@test.com", "07845376542", "Test2@123", "no"},
                {"test", "three", "three@test.com", "07845376543", "Test3@133", "yes"}
        };
    }

    @Description("Test Registration with Object Array")
    @Test(dataProvider = "getUserRegistrationTestData")
    public void userRegisterDataProviderTest(String firstName, String lastName, String email,
                                             String telephone, String password, String subscribe) {

        registrationPage.accountRegistration(firstName, lastName, email,
                telephone, password, subscribe);
    }

    @DataProvider
    public Object[][] getUserRegistrationTestExcelData() {
        return ExcelReader.getTestData("register");
    }

    @Description("Test Registration with Excel")
    @Test(dataProvider = "getUserRegistrationTestExcelData")
    public void userRegisterDataProviderExcelTest(String firstName, String lastName, String email,
                                                  String telephone, String password, String subscribe) {

        registrationPage.accountRegistration(firstName, lastName, email,
                telephone, password, subscribe);
    }

    @Description("Test Registration hardcoded")
    @Test
    public void userRegisterHardCodedTest() {
        registrationPage.accountRegistration("test", "one", "one@test.com",
                "07845376543", "Test@123", "yes");
    }

    @Description("Test Registration")
    @Test
    public void userRegisterTest() {
        registrationPage.accountRegistration("test", "one", "one@test.com",
                "07845376543", "Test@123", "yes");
    }


}
