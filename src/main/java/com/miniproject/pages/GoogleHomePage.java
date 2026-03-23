package com.miniproject.pages;

import com.miniproject.base.BasePage;
import com.miniproject.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class GoogleHomePage extends BasePage {

    // --- Locators (defined in constructor) ---
    private final By searchBox;
    private final By searchButton;
    private final By feelingLuckyButton;

    public GoogleHomePage(WebDriver driver) {
        super(driver);
        this.searchBox = By.name("q");
        this.searchButton = By.name("btnK");
        this.feelingLuckyButton = By.name("btnI");
    }

    // --- Page Actions ---

    public GoogleHomePage open() {
        navigateTo(Config.getBaseURL());
        return this;
    }

    public GoogleResultsPage searchFor(String query) {
        type(searchBox, query);
        findElement(searchBox).sendKeys(Keys.ENTER);
        return new GoogleResultsPage(driver);
    }

    public boolean isSearchBoxDisplayed() {
        return isElementDisplayed(searchBox);
    }
}
