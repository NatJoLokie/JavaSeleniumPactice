package com.qa.opencart.pages;

import com.qa.opencart.logger.Log;
import com.qa.opencart.utility.ElementUtil;
import org.openqa.selenium.WebDriver;

public class ShoppingCartPage {
    protected WebDriver driver;
    private ElementUtil elementUtil;

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    public String getShoppingCartPageTitle() {

        String title = elementUtil.waitForTitleEquals("Shopping Cart", 5);
//        System.out.println("title is : " + title);
        Log.info("title is : " + title);
        return title;
    }


    public String getShoppingCartPageURL() {
        String url = elementUtil.waitForURLContains("route=checkout/cart", 5);
//        System.out.println("url is :" + url);
        Log.info("url is :" + url);
        return url;
    }


}
