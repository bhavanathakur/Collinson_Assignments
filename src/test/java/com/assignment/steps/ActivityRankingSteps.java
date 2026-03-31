package com.assignment.steps;

import com.assignment.BaseTest;
import com.assignment.pages.SearchScreen;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ActivityRankingSteps {

    private SearchScreen searchScreen;

    // ── Given ────────────────────────────────────────────────────────────────

    @Given("the app is open on the search screen")
    public void appIsOpenOnSearchScreen() {
        searchScreen = new SearchScreen(BaseTest.driver);
    }

    // ── When / And ───────────────────────────────────────────────────────────

    @When("the user types {string} in the city search field")
    public void userTypesInSearchField(String city) {
        searchScreen.typeCity(city);
    }

    @And("selects {string} from the autocomplete suggestions")
    public void selectsFromAutocompleteSuggestions(String city) {
        searchScreen.selectSuggestion(city);
    }

    @And("autocomplete suggestions are visible")
    public void autocompleteVisible() {
        Assert.assertTrue(searchScreen.isSuggestionListVisible(),
                "Autocomplete should be visible before this step");
    }

    @And("the user clears the search field")
    public void userClearsSearchField() {
        searchScreen.clearSearchField();
    }

    @And("the user presses the back button")
    public void userPressesBackButton() {
        searchScreen.pressBackButton();
    }

    @And("the user taps the retry button")
    public void userTapsRetryButton() {
        searchScreen.tapRetryButton();
    }

    // ── Then ─────────────────────────────────────────────────────────────────

    @Then("the activity ranking results should be displayed for 7 days")
    public void activityRankingResultsDisplayed() {
        int cardCount = searchScreen.getActivityCardCount();
        Assert.assertEquals(cardCount, 7,
                "Expected 7 activity cards but found " + cardCount);
    }

    @Then("autocomplete suggestions should appear on screen")
    public void autocompleteSuggestionsAppear() {
        Assert.assertTrue(searchScreen.isSuggestionListVisible(),
                "Autocomplete suggestions should be visible after typing");
    }

    @Then("each suggestion should contain {string}")
    public void eachSuggestionShouldContain(String prefix) {
        Assert.assertTrue(searchScreen.allSuggestionsContain(prefix),
                "All suggestions should contain the prefix: " + prefix);
    }

    @Then("no autocomplete suggestions should appear")
    public void noAutocompleteSuggestionsAppear() {
        Assert.assertTrue(searchScreen.isNoSuggestionVisible(),
                "No suggestions should appear for this input");
    }

    @Then("every activity card should have a date displayed")
    public void everyCardHasDate() {
        Assert.assertTrue(searchScreen.allCardsHaveDate(),
                "One or more activity cards is missing a date");
    }

    @Then("every activity card should show a rank between 1 and 10")
    public void everyCardHasValidRank() {
        Assert.assertTrue(searchScreen.allCardsHaveValidRank(),
                "One or more activity cards has a rank outside 1–10");
    }

    @Then("every activity card should have a reasoning text")
    public void everyCardHasReasoning() {
        Assert.assertTrue(searchScreen.allCardsHaveReasoning(),
                "One or more activity cards is missing the weather reasoning");
    }

    @Then("every activity card should show a valid activity type")
    public void everyCardHasValidActivityType() {
        Assert.assertTrue(searchScreen.allCardsHaveValidActivityType(),
                "One or more activity cards has an unsupported activity type");
    }

    @Then("a loading indicator should be visible")
    public void loadingIndicatorVisible() {
        Assert.assertTrue(searchScreen.isLoadingIndicatorVisible(),
                "Loading indicator should appear while results are fetching");
    }

    @Then("an error message should be displayed to the user")
    public void errorMessageDisplayed() {
        Assert.assertTrue(searchScreen.isErrorMessageVisible(),
                "Error message should be visible when API fails");
    }

    @Then("a retry button should be visible")
    public void retryButtonVisible() {
        Assert.assertTrue(searchScreen.isRetryButtonVisible(),
                "Retry button should be shown alongside the error message");
    }

    @Then("the search field should still contain {string}")
    public void searchFieldShouldContain(String expectedText) {
        String actual = searchScreen.getSearchFieldText();
        Assert.assertEquals(actual, expectedText,
                "Search field text should be preserved. Expected: "
                        + expectedText + " but got: " + actual);
    }
}
