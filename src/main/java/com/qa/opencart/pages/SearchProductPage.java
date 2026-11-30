package com.qa.opencart.pages;

import com.qa.opencart.logger.Log;
import com.qa.opencart.utility.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchProductPage {
    protected WebDriver driver;
    protected ElementUtil elementUtil;


    public SearchProductPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    private By products = By.cssSelector("div.product-layout");

    public int searchProductCount() {
        return elementUtil.waitForElementsVisible(products, 7).size();
    }

    public ProductInfoPage selectProduct(String productName) {
        System.out.println("Select product... " + productName);
        Log.info("Select product... " + productName);
        elementUtil.waitForElementVisible(By.linkText(productName), 3).click();

        return new ProductInfoPage(driver);

    }


}
