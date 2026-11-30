package com.qa.opencart.pages;

import com.qa.opencart.utility.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductInfoPage {
    protected WebDriver driver;
    private ElementUtil elementUtil;

    public ProductInfoPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    private final By productHeader = By.cssSelector("div#content h1");
    private final By productThumbnails = By.cssSelector(".thumbnails img");
    private final By productDetailItems = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
    private final By productPricingItems = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");
    private final By addToCartButton = By.cssSelector("button#button-cart");
    private final By addToCartSuccessBanner = By.cssSelector("div.alert-success");
    private final By shoppingCartLink = By.cssSelector(".alert-success a[href$='checkout/cart']");

    Map<String, String> productMap = new HashMap<>();

    public String getProductHeader() {
        return elementUtil.doGetElementText(productHeader);
    }

    public int getImagesCount() {
        return elementUtil.waitForElementsVisible(productThumbnails, 7).size();
    }

    private ProductInfoPage getProductDetails() {
        String productKey = null;
        String productValue = null;
        List<WebElement> productDetails = elementUtil.waitForElementsVisible(productDetailItems, 3);
        for (WebElement productsEle : productDetails) {
            String products = productsEle.getText();
            productKey = products.split(":")[0].trim();
            productValue = products.split(":")[1].trim();
            productMap.put(productKey, productValue);
        }

        return this;
    }

    private void getProductPriceDetails() {

        List<WebElement> priceElements = elementUtil.getElements(productPricingItems);
        String actPrice = priceElements.get(0).getText().trim();
        String exTaxKey = priceElements.get(1).getText().split(":")[0].trim();
        String exTaxPrice = priceElements.get(1).getText().split(":")[1].trim();
        productMap.put("actualProductPrice", actPrice);
        productMap.put(exTaxKey, exTaxPrice);

    }

    public Map<String, String> getProductDetailMap() {
        productMap.put("header", getProductHeader());
        productMap.put("image Count", String.valueOf(getImagesCount()));
        getProductDetails().getProductPriceDetails();
        return productMap;
    }

    public void addProductToCart() {

        elementUtil.doClickWhenReady(addToCartButton, 7);

    }

    public String verifyProductAddedSuccessfully() {
        return elementUtil.waitForElementVisible(addToCartSuccessBanner, 5).getText();
    }

    public ShoppingCartPage selectShoppingCart() {
        elementUtil.doClickWhenReady(shoppingCartLink, 7);

        return new ShoppingCartPage(driver);
    }


}
