package com.miniproject.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Navigation ---

    public void navigateTo(String url) {
        driver.get(url);
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void goBack() {
        driver.navigate().back();
    }

    // --- Element Interaction ---

    public void click(By locator) {
        waitForElementClickable(locator).click();
    }

    public void type(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public void submitForm(By locator) {
        waitForElementVisible(locator).submit();
    }

    public String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    public String getAttribute(By locator, String attribute) {
        return waitForElementVisible(locator).getAttribute(attribute);
    }

    // --- Waits ---

    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForElementInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public List<WebElement> waitForAllElementsVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    // --- Element State ---

    public boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementEnabled(By locator) {
        return driver.findElement(locator).isEnabled();
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    // --- Common Auth Actions (override in page-specific classes if needed) ---

    public void login(By usernameLocator, By passwordLocator, By submitLocator,
                      String username, String password) {
        type(usernameLocator, username);
        type(passwordLocator, password);
        click(submitLocator);
    }

    public void logout(By logoutLocator) {
        click(logoutLocator);
    }

    public void signIn(By signInLocator) {
        click(signInLocator);
    }

    // --- File Upload ---

    public void uploadFile(By fileInputLocator, String filePath) {
        driver.findElement(fileInputLocator).sendKeys(filePath);
    }

    // --- Debug ---

    /**
     * Pauses test execution for manual inspection.
     * Prints current URL and waits for Enter key in the terminal.
     * Similar to Playwright's page.pause() for debugging.
     */
    public void pause() {
        System.out.println("\n========== TEST PAUSED ==========");
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title:  " + driver.getTitle());
        System.out.println("Inspect the browser, then press ENTER to continue...");
        System.out.println("=================================\n");
        try {
            new BufferedReader(new InputStreamReader(System.in)).readLine();
        } catch (Exception e) {
            System.out.println("Could not read input, resuming test...");
        }
    }
}
