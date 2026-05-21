package com.qentelli.MavenPratice.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.MavenPratice.base.BaseTest;
import com.qentelli.MavenPratice.pages.LoginPage;
import com.qentelli.MavenPratice.pages.ProductPage;

public class ProductPageTest extends BaseTest {

    @Test(priority = 2)

    public void verifyAddingTwoProducts() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductPage productPage =
                new ProductPage(driver);

        Assert.assertEquals(
                productPage.getProductTitle(),
                "Products");

        List<String> products =
                productPage.addTwoProducts();

        Assert.assertEquals(
                products.size(),
                2);

        productPage.clickCartIcon();
    }
}