package com.qentelli.MavenPratice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.MavenPratice.utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(className = "title")
    private WebElement overviewTitle;

    @FindBy(className = "summary_subtotal_label")
    private WebElement itemTotal;

    @FindBy(className = "summary_tax_label")
    private WebElement tax;

    @FindBy(className = "summary_total_label")
    private WebElement finalTotal;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement successMessage;

    public void enterCheckoutInformation(
            String fName,
            String lName,
            String zipCode) {

        firstName.sendKeys(fName);

        lastName.sendKeys(lName);

        postalCode.sendKeys(zipCode);
    }

    public void clickContinue() {

        continueButton.click();
    }

    public String getOverviewTitle() {

        return overviewTitle.getText();
    }

    public boolean isItemTotalDisplayed() {

        return itemTotal.isDisplayed();
    }

    public boolean isTaxDisplayed() {

        return tax.isDisplayed();
    }

    public boolean isFinalTotalDisplayed() {

        return finalTotal.isDisplayed();
    }

    public void clickFinish() {

        finishButton.click();
    }

    public String getSuccessMessage() {

        WaitUtils.waitForVisible(
                driver,
                successMessage,
                10);

        return successMessage.getText();
    }

   
}