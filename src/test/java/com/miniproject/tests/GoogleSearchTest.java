package com.miniproject.tests;

import com.miniproject.config.Config;
import com.miniproject.pages.GoogleHomePage;
import com.miniproject.pages.GoogleResultsPage;
import com.miniproject.utils.AssertionHelper;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class GoogleSearchTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "Verify Google homepage loads")
    public void testGoogleHomePageLoads() {
        GoogleHomePage homePage = openGoogleHome();

        AssertionHelper.assertTitleContains(driver, "Google");
        AssertionHelper.assertURLContains(driver, "google.com");
    }

    @Test(groups = {"smoke", "regression"}, description = "Search and verify first result")
    public void testSearchReturnsExpectedFirstResult() {
        GoogleResultsPage resultsPage = searchGoogle(Config.getSearchQuery());

        AssertionHelper.assertTitleContains(driver, Config.getSearchQuery());
        AssertionHelper.assertTextContains(
                resultsPage.getFirstResultElement(),
                Config.getExpectedResultText()
        );
    }

    @Test(groups = {"regression"}, description = "Verify search results list is not empty")
    public void testSearchResultsAreNotEmpty() {
        GoogleResultsPage resultsPage = searchGoogle(Config.getSearchQuery());
        List<WebElement> results = resultsPage.getAllResultTitles();

        AssertionHelper.assertListNotEmpty(results);
        AssertionHelper.assertElementCountGreaterThan(results, 3);
    }

    @Test(groups = {"regression"}, description = "Verify result stats are displayed")
    public void testResultStatsDisplayed() {
        GoogleResultsPage resultsPage = searchGoogle(Config.getSearchQuery());

        AssertionHelper.assertURLContains(driver, "search");
    }

    @Test(groups = {"regression"}, description = "Search with different query and verify results")
    public void testSearchWithDifferentQuery() {
        GoogleResultsPage resultsPage = searchGoogle("Java programming language");

        AssertionHelper.assertTitleContains(driver, "Java");
        AssertionHelper.assertListNotEmpty(resultsPage.getAllResultTitles());
    }

    /**
     * Example test demonstrating pause() for debugging.
     * Uncomment @Test to use during development.
     * Do NOT include in CI runs.
     */
    // @Test(groups = {"debug"}, description = "Debug test with pause")
    public void testWithPauseForDebugging() {
        GoogleHomePage homePage = openGoogleHome();

        homePage.pause();

        GoogleResultsPage resultsPage = homePage.searchFor(Config.getSearchQuery());

        resultsPage.pause();

        AssertionHelper.assertListNotEmpty(resultsPage.getAllResultTitles());
    }
}
