package com.miniproject.pages;

import com.miniproject.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class GoogleResultsPage extends BasePage {

    // --- Locators (defined in constructor) ---
    private final By resultLinks;
    private final By firstResultLink;
    private final By searchBox;
    private final By resultStats;

    public GoogleResultsPage(WebDriver driver) {
        super(driver);
        this.resultLinks = By.cssSelector("div#search a h3");
        this.firstResultLink = By.cssSelector("div#search a h3");
        this.searchBox = By.name("q");
        this.resultStats = By.id("result-stats");
    }

    // --- Page Actions ---

    public String getFirstResultText() {
        return getText(firstResultLink);
    }

    public WebElement getFirstResultElement() {
        return waitForElementVisible(firstResultLink);
    }

    public List<WebElement> getAllResultTitles() {
        return waitForAllElementsVisible(resultLinks);
    }

    public int getResultCount() {
        return findElements(resultLinks).size();
    }

    public boolean hasResults() {
        return isElementDisplayed(resultStats);
    }

    public GoogleResultsPage newSearch(String query) {
        type(searchBox, query);
        findElement(searchBox).submit();
        return this;
    }

    public void clickFirstResult() {
        click(firstResultLink);
    }
}
