package com.qentelli.MavenPratice.tests;
 
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
 
import com.qentelli.MavenPratice.base.BaseTest;
import com.qentelli.MavenPratice.pages.LoginPage;
import com.qentelli.MavenPratice.utils.ExcelReader;
import org.apache.logging.log4j.LogManager; 

import org.apache.logging.log4j.Logger;

 
public class LoginTest extends BaseTest {
	  private static final Logger log = LogManager.getLogger(LoginTest.class); 

	  
 
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
 
        return ExcelReader.getExcelData(
                "logindata.xlsx",
                "LoginSheet");
    }
   
    @Test(priority=1,dataProvider = "loginData")
    public void verifyLogin(
            String username,
            String password,
            String expectedResult) {
 
        LoginPage loginPage =
                new LoginPage(driver);
        log.info("loginStarted");
 
        loginPage.login(username, password);
 
        if (expectedResult.equalsIgnoreCase("valid")) {
 
            Assert.assertEquals(
                    loginPage.getProductPageTitle(),
                    "Products");
            log.debug("login completed");
        }
 
        else {
 
            Assert.assertTrue(
                    loginPage.getErrorMessage()
                            .contains("Epic sadface"));
        }
    }
}
 