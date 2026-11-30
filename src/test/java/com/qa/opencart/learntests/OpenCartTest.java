package com.qa.opencart.learntests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenCartTest extends BaseTest {

    @Test
    public void getTitle() {

        String title = driver.getTitle();
        System.out.println(title);
        Assert.assertEquals(title, "Your Store", "The expected and actual title are equal");

    }

}
