package com.qentelli.MavenPratice.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qentelli.MavenPratice.base.BaseTest;

import com.qentelli.MavenPratice.utils.ExtentManager;
import com.qentelli.MavenPratice.utils.ScreenshotUtils;

public class TestListener
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getInstance();

    ExtentTest test;

    @Override
    public void onStart(
            ITestContext context) {

        System.out.println(
                "===== TEST EXECUTION STARTED =====");
    }

    @Override
    public void onFinish(
            ITestContext context) {

        System.out.println(
                "===== TEST EXECUTION FINISHED =====");

        extent.flush();

        System.out.println(
                "Extent Report Generated Successfully");
    }

    @Override
    public void onTestStart(
            ITestResult result) {

        System.out.println(
                "STARTED : "
                + result.getName());

        test =
                extent.createTest(
                        result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	 
        test.pass("Test Passed");
 
        try {
 
            if(result.getName().equalsIgnoreCase(
                             "verifyCartAndCheckoutFlow")) {
 
                Object currentClass =result.getInstance();
 
                WebDriver driver =((BaseTest) currentClass)
                                .getDriver();
 
                if(driver != null) {
 
                    String screenshotPath =ScreenshotUtils.captureScreenshot(
                                    driver,
                                    "CheckoutSuccess");
 
                    test.addScreenCaptureFromPath(screenshotPath);
 
                    System.out.println("Checkout Success Screenshot Captured");
                }
            }
 
        } catch (Exception e) {
 
            System.out.println("Unable to capture checkout screenshot");
        }
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        System.out.println(
                "FAILED : "
                + result.getName());

        System.out.println(
                "REASON : "
                + result.getThrowable());

        test.fail(result.getThrowable());

        BaseTest base =
                (BaseTest) result.getInstance();

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        base.getDriver(),
                        result.getName());

        System.out.println(
                "Screenshot Captured : "
                + screenshotPath);

        try {

            test.addScreenCaptureFromPath(
                    screenshotPath);

            System.out.println(
                    "Screenshot Attached To Report");

        } catch (Exception e) {

            System.out.println(
                    "Unable To Attach Screenshot");
        }
    }

    @Override
    public void onTestSkipped(
            ITestResult result) {

        System.out.println(
                "SKIPPED : "
                + result.getName());

        test.skip("Test Skipped");
    }
}