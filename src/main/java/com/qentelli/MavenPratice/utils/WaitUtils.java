package com.qentelli.MavenPratice.utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    // WAIT FOR VISIBILITY

    public static void waitForVisible(
            WebDriver driver,
            WebElement element,
            int timeOut) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeOut));

        wait.until(
                ExpectedConditions
                        .visibilityOf(element));
    }

    // WAIT FOR CLICKABLE

    public static void waitForClickable(
            WebDriver driver,
            WebElement element,
            int timeOut) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeOut));

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(element));
    }
    public static void waitForCartCountToBe(
            WebDriver driver,
            List<WebElement> elements,
            int expectedCount,
            int timeOut) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeOut));

        wait.until(driver1 ->
                elements.size() == expectedCount);
    }
    public static void waitForElements(
            WebDriver driver,
            By locator,
            int timeOut) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeOut));

        wait.until(
                ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(
                                locator));
    }
    public static void waitForUrlContains(
            WebDriver driver,
            String value,
            int timeOut) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeOut));

        wait.until(
                ExpectedConditions
                        .urlContains(value));
    }
}