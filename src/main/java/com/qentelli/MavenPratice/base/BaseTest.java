package com.qentelli.MavenPratice.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.MavenPratice.utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        
        ConfigReader.loadconfig();

        
        String browser =
                ConfigReader.getProperty("browser");

        String url =
                ConfigReader.getProperty("url");

        int implicitWait =
                Integer.parseInt(
                        ConfigReader.getProperty(
                                "implicitWait"));

        if (browser.equalsIgnoreCase("chrome")) {
        	 
            ChromeOptions options = new ChromeOptions();
 
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--incognito");
 
            driver = new ChromeDriver(options);
        }
        
        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                implicitWait));

        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
    public WebDriver getDriver() {
    	return driver;
    }
}