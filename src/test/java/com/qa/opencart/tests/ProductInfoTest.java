package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.pages.ShoppingCartPage;
import io.qameta.allure.Description;
import net.bytebuddy.build.Plugin;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class ProductInfoTest extends BaseTest {

    @BeforeClass
    public void infoPageSetUp() {
        accountsPage = loginPage.doLogin(prop.getProperty("userName"), prop.getProperty("password"));
    }

    @Description("Test Product Header")
    @Test
    public void productHeaderTest() {
        searchProductPage = accountsPage.doSearchForProduct("Macbook");
        productInfoPage = searchProductPage.selectProduct("MacBook Pro");
        Assert.assertEquals(productInfoPage.getProductHeader(), "MacBook Pro");
    }

    @Description("Test Product Image Count")
    @Test
    public void productImageCountTest() {
        searchProductPage = accountsPage.doSearchForProduct("Macbook");
        productInfoPage = searchProductPage.selectProduct("MacBook Pro");
        Assert.assertEquals(productInfoPage.getImagesCount(), 4);
    }

    @Description("Test Product Details and Price")
    @Test
    public void productDetailsAndPriceTest() {
        searchProductPage = accountsPage.doSearchForProduct("imac");
        productInfoPage = searchProductPage.selectProduct("iMac");
        Map<String, String> actualProductDetailMap = productInfoPage.getProductDetailMap();

        System.out.println(actualProductDetailMap.toString());

//        Assert.assertEquals(actualProductDetailMap.get("header"), "iMac", "Header");
        softAssert.assertEquals(actualProductDetailMap.get("header"), "iMac", "Header");
//        Assert.assertEquals(actualProductDetailMap.get("Brand"), "Apple", "Brand");
        softAssert.assertEquals(actualProductDetailMap.get("Brand"), "Apple", "Brand");
//        Assert.assertEquals(actualProductDetailMap.get("Product Code"), "Product 14", "Product Code");
        softAssert.assertEquals(actualProductDetailMap.get("Product Code"), "Product 14", "Product Code");
//        Assert.assertEquals(actualProductDetailMap.get("Availability"), "Out Of Stock", "Availability");
        softAssert.assertEquals(actualProductDetailMap.get("Availability"), "Out Of Stock", "Availability");
//        Assert.assertEquals(actualProductDetailMap.get("Ex Tax"), "$100.00", "Expected Tax");
        softAssert.assertEquals(actualProductDetailMap.get("Ex Tax"), "$100.00", "Expected Tax");
//        Assert.assertEquals(actualProductDetailMap.get("actualProductPrice"), "$122.00", "Actual Product Price");
        softAssert.assertEquals(actualProductDetailMap.get("actualProductPrice"), "$122.00", "Actual Product Price");
//        Assert.assertEquals(actualProductDetailMap.get("image Count"), "3", "Image Count");
        softAssert.assertEquals(actualProductDetailMap.get("image Count"), "3", "Image Count");

        softAssert.assertAll();

    }

    @Description("Test Product Adding item to cart")
    @Test
    public void productInfoAddingItemToCartTest() {
        searchProductPage = accountsPage.doSearchForProduct("imac");
        productInfoPage = searchProductPage.selectProduct("iMac");
        productInfoPage.addProductToCart();
        String actualProductAddedSuccessfullyBanner = productInfoPage.verifyProductAddedSuccessfully();
        String expectedProductAddedSuccessfullyBanner = "Success: You have added iMac to your shopping cart!";
        Assert.assertTrue(actualProductAddedSuccessfullyBanner.contains(expectedProductAddedSuccessfullyBanner), "Success Banner");

        shoppingCartPage = productInfoPage.selectShoppingCart();

        softAssert.assertEquals(shoppingCartPage.getShoppingCartPageTitle(), "Shopping Cart", "Shopping Cart Title");
        softAssert.assertTrue(shoppingCartPage.getShoppingCartPageURL().contains("route=checkout/cart"), "Shopping Cart URL");

        softAssert.assertAll();
    }

//    @Test
//    public void productInfoGoToShoppingCartTest() {
//        productInfoPage.selectShoppingCart();
//    }


}
