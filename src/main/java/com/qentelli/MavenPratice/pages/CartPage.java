package com.qentelli.MavenPratice.pages;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.MavenPratice.utils.WaitUtils;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    private WebElement cartTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartProducts;

    @FindBy(xpath = "(//button[contains(text(),'Remove')])[1]")
    private WebElement removeButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public String getCartTitle() {

        WaitUtils.waitForVisible(
                driver,
                cartTitle,
                10);

        return cartTitle.getText();
    }
    
    public int getCartProductCount() {

    	return driver.findElements(
    	        By.className(
    	               "cart_item"))
    	        .size();
    }
    public void removeOneProduct() {

        WaitUtils.waitForClickable(
                driver,
                removeButton,
                10);

        removeButton.click();
    }

    public void clickCheckout() {

        WaitUtils.waitForClickable(
                driver,
                checkoutButton,
                10);

        checkoutButton.click();
    }
}