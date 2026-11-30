package com.qa.opencart.learntests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {


    @Test
    public void getTitle() {
        String title = driver.getTitle();
        System.out.println(title);
        Assert.assertEquals(title, "Googlle", "The expected and actual title are equal");
    }

    @Test
    public void getUrl() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
        Assert.assertEquals(currentUrl, "https://www.google.com/", "The expected and actual url are equal");
    }


}
