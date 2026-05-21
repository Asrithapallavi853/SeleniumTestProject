package com.qentelli.MavenPratice.pages;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import com.qentelli.MavenPratice.utils.WaitUtils;
public class LoginPage {
 
    private WebDriver driver;
 
    @FindBy(id = "user-name")
    private WebElement usernameTextBox;
 
    @FindBy(id = "password")
    private WebElement passwordTextBox;
 
    @FindBy(id = "login-button")
    private WebElement loginButton;
 
    @FindBy(className = "title")
    private WebElement productsTitle;
 
    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;
 
    public LoginPage(WebDriver driver) {
 
        this.driver = driver;
 
        PageFactory.initElements(driver, this);
    }
 
    public void enterUsername(String username) {
 
        WaitUtils.waitForVisible(
                driver,
                usernameTextBox,
                10);
 
        usernameTextBox.sendKeys(username);
    }
 
    public void enterPassword(String password) {
 
        passwordTextBox.sendKeys(password);
    }
 
    public void clickLoginButton() {
 
        loginButton.click();
    }
 
    public void login(
            String username,
            String password) {
 
        enterUsername(username);
 
        enterPassword(password);
 
        clickLoginButton();
    }
 
    public String getProductPageTitle() {
 
        WaitUtils.waitForVisible(
                driver,
                productsTitle,
                10);
 
        return productsTitle.getText();
    }
 
    public String getErrorMessage() {
 
        WaitUtils.waitForVisible(
                driver,
                errorMessage,
                10);
 
        return errorMessage.getText();
    }
}
 