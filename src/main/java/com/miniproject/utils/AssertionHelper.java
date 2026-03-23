package com.miniproject.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class AssertionHelper {

    public static void assertTitleContains(WebDriver driver, String expectedText) {
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains(expectedText),
                "Expected title to contain '" + expectedText + "' but was '" + actualTitle + "'");
    }

    public static void assertTitleEquals(WebDriver driver, String expectedTitle) {
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle,
                "Expected title '" + expectedTitle + "' but was '" + actualTitle + "'");
    }

    public static void assertURLContains(WebDriver driver, String expectedText) {
        String actualURL = driver.getCurrentUrl();
        Assert.assertTrue(actualURL.contains(expectedText),
                "Expected URL to contain '" + expectedText + "' but was '" + actualURL + "'");
    }

    public static void assertElementVisible(WebElement element) {
        Assert.assertTrue(element.isDisplayed(),
                "Expected element to be visible but it was not");
    }

    public static void assertElementNotVisible(WebElement element) {
        Assert.assertFalse(element.isDisplayed(),
                "Expected element to be hidden but it was visible");
    }

    public static void assertTextContains(WebElement element, String expectedText) {
        String actualText = element.getText();
        Assert.assertTrue(actualText.toLowerCase().contains(expectedText.toLowerCase()),
                "Expected element text to contain '" + expectedText + "' but was '" + actualText + "'");
    }

    public static void assertTextEquals(WebElement element, String expectedText) {
        String actualText = element.getText();
        Assert.assertEquals(actualText, expectedText,
                "Expected text '" + expectedText + "' but was '" + actualText + "'");
    }

    public static void assertElementEnabled(WebElement element) {
        Assert.assertTrue(element.isEnabled(),
                "Expected element to be enabled but it was not");
    }

    public static void assertListNotEmpty(List<WebElement> elements) {
        Assert.assertFalse(elements.isEmpty(),
                "Expected list of elements to not be empty");
    }

    public static void assertElementCount(List<WebElement> elements, int expectedCount) {
        Assert.assertEquals(elements.size(), expectedCount,
                "Expected " + expectedCount + " elements but found " + elements.size());
    }

    public static void assertElementCountGreaterThan(List<WebElement> elements, int minCount) {
        Assert.assertTrue(elements.size() > minCount,
                "Expected more than " + minCount + " elements but found " + elements.size());
    }
}
