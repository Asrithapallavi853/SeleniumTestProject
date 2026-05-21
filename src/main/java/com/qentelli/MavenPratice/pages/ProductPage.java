package com.qentelli.MavenPratice.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.MavenPratice.utils.WaitUtils;

public class ProductPage {

    private WebDriver driver;

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    private WebElement productTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    public String getProductTitle() {

        WaitUtils.waitForVisible(driver, productTitle, 10);

        return productTitle.getText();
    }

    public List<String> addTwoProducts() {

        WaitUtils.waitForElements(
                driver,
                By.className(
                        "inventory_item"),
                10);

        List<String> addedProducts =
                new ArrayList<>();

        for (int i = 0; i < 2; i++) {

            WebElement product =
                    products.get(i);

            String productName =
                    product.findElement(
                            By.className(
                                    "inventory_item_name"))
                            .getText();

            WebElement addButton =
                    product.findElement(
                            By.xpath(
                                    ".//button[contains(text(),'Add to cart')]"));

            WaitUtils.waitForClickable(
                    driver,
                    addButton,
                    10);

            addButton.click();

            System.out.println(
                    productName
                    + " added to cart");

            addedProducts.add(productName);
        }

        return addedProducts;
    }

    public void clickCartIcon() {

        WaitUtils.waitForClickable(
                driver,
                cartIcon,
                10);

        cartIcon.click();

        WaitUtils.waitForVisible(
                driver,
                driver.findElement(
                        By.className(
                                "cart_list")),
                10);

        System.out.println(
                "Cart page opened");
    }
}