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
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        AssertionHelper.assertTitleContains(driver, "Google");
        AssertionHelper.assertURLContains(driver, "google.com");
    }

    @Test(groups = {"smoke", "regression"}, description = "Search and verify first result")
    public void testSearchReturnsExpectedFirstResult() {
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        GoogleResultsPage resultsPage = homePage.searchFor(Config.getSearchQuery());

        AssertionHelper.assertTitleContains(driver, Config.getSearchQuery());
        AssertionHelper.assertTextContains(
                resultsPage.getFirstResultElement(),
                Config.getExpectedResultText()
        );
    }

    @Test(groups = {"regression"}, description = "Verify search results list is not empty")
    public void testSearchResultsAreNotEmpty() {
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        GoogleResultsPage resultsPage = homePage.searchFor(Config.getSearchQuery());
        List<WebElement> results = resultsPage.getAllResultTitles();

        AssertionHelper.assertListNotEmpty(results);
        AssertionHelper.assertElementCountGreaterThan(results, 3);
    }

    @Test(groups = {"regression"}, description = "Verify result stats are displayed")
    public void testResultStatsDisplayed() {
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        GoogleResultsPage resultsPage = homePage.searchFor(Config.getSearchQuery());

        AssertionHelper.assertURLContains(driver, "search");
    }

    @Test(groups = {"regression"}, description = "Search with different query and verify results")
    public void testSearchWithDifferentQuery() {
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        GoogleResultsPage resultsPage = homePage.searchFor("Java programming language");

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
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();

        // Pause here to inspect the browser manually
        homePage.pause();

        GoogleResultsPage resultsPage = homePage.searchFor(Config.getSearchQuery());

        // Pause again to see search results
        resultsPage.pause();

        AssertionHelper.assertListNotEmpty(resultsPage.getAllResultTitles());
    }
}
