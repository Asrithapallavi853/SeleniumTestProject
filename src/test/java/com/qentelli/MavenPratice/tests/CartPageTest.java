package com.qentelli.MavenPratice.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.MavenPratice.base.BaseTest;
import com.qentelli.MavenPratice.pages.CartPage;
import com.qentelli.MavenPratice.pages.CheckoutPage;
import com.qentelli.MavenPratice.pages.LoginPage;
import com.qentelli.MavenPratice.pages.ProductPage;
import com.qentelli.MavenPratice.utils.ScreenshotUtils;

public class CartPageTest extends BaseTest {

    @Test(priority = 3)

    public void verifyCartAndCheckoutFlow() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductPage productPage =
                new ProductPage(driver);

        productPage.addTwoProducts();

        productPage.clickCartIcon();
        

        CartPage cartPage =
                new CartPage(driver);
        Assert.assertEquals(
                cartPage.getCartTitle(),
                "Your Cart");

        Assert.assertEquals(
                cartPage.getCartProductCount(),
                2);


        cartPage.removeOneProduct();

        Assert.assertEquals(
                cartPage.getCartProductCount(),
                1);

        cartPage.clickCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);
        String firstName = "John";

        String lastName = "David";

        String postalCode = "500001";

       
        checkoutPage.enterCheckoutInformation(
                firstName,
                lastName,
                postalCode);

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getOverviewTitle(),
                "Checkout: Overview");

        Assert.assertTrue(
                checkoutPage.isItemTotalDisplayed());

        Assert.assertTrue(
                checkoutPage.isTaxDisplayed());

        Assert.assertTrue(
                checkoutPage.isFinalTotalDisplayed());

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your order!");

 
        ScreenshotUtils.captureScreenshot(
                driver,
                "OrderSuccessPage");
        
    }
}