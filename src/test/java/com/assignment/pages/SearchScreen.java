package com.assignment.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class SearchScreen {

    private AppiumDriver driver;
    private WebDriverWait wait;

    private By searchField      = By.xpath("//android.widget.EditText[@content-desc='city-search-field']");
    private By autocompleteItem = By.xpath("//*[@content-desc='autocomplete-item']");
    private By activityCards    = By.xpath("//*[@content-desc='activity-card']");
    private By errorMessage     = By.xpath("//*[@content-desc='error-message']");
    private By retryButton      = By.xpath("//*[@content-desc='retry-button']");
    private By loadingIndicator = By.xpath("//*[@content-desc='loading-indicator']");
    private By noResultsLabel   = By.xpath("//*[@content-desc='autocomplete-empty-msg']");
    private By clearButton      = By.xpath("//*[@content-desc='clear-search-btn']");

    private static final List<String> VALID_ACTIVITIES = Arrays.asList(
            "Skiing", "Surfing", "Outdoor Sightseeing", "Indoor Sightseeing"
    );

    public SearchScreen(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void typeCity(String cityName) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(searchField));
        field.click();
        field.sendKeys(cityName);
        try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public void selectSuggestion(String city) {
        WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@text='" + city + "' or @label='" + city + "']")));
        suggestion.click();
    }

    public void clearSearchField() {
        try {
            driver.findElement(clearButton).click();
        } catch (Exception e) {
            // fallback - clear via field directly
            WebElement field = driver.findElement(searchField);
            field.clear();
        }
        try { Thread.sleep(300); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
    }

    public void pressBackButton() {
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
        try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public void tapRetryButton() {
        WebElement retry = wait.until(ExpectedConditions.elementToBeClickable(retryButton));
        retry.click();
    }

    public String getSearchFieldText() {
        return driver.findElement(searchField).getText();
    }

    // ── Visibility checks ────────────────────────────────────────────────────

    public boolean isSuggestionListVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteItem));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isNoSuggestionVisible() {
        try {
            driver.findElement(noResultsLabel);
            return true;
        } catch (Exception e) {
            return !isSuggestionListVisible();
        }
    }

    public boolean isErrorMessageVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRetryButtonVisible() {
        try {
            return driver.findElement(retryButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoadingIndicatorVisible() {
        try {
            return driver.findElement(loadingIndicator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Suggestion content checks ────────────────────────────────────────────

    public List<WebElement> getSuggestions() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteItem));
        return driver.findElements(autocompleteItem);
    }

    public boolean allSuggestionsContain(String prefix) {
        List<WebElement> suggestions = getSuggestions();
        for (WebElement s : suggestions) {
            if (!s.getText().toLowerCase().contains(prefix.toLowerCase())) {
                return false;
            }
        }
        return !suggestions.isEmpty();
    }

    // ── Activity card checks ─────────────────────────────────────────────────

    public int getActivityCardCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(activityCards));
            return driver.findElements(activityCards).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public List<WebElement> getActivityCards() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(activityCards));
        return driver.findElements(activityCards);
    }

    public boolean allCardsHaveDate() {
        for (WebElement card : getActivityCards()) {
            String date = getChildText(card, "activity-date");
            if (date == null || date.trim().isEmpty()) return false;
        }
        return true;
    }

    public boolean allCardsHaveValidRank() {
        for (WebElement card : getActivityCards()) {
            String rankText = getChildText(card, "activity-rank");
            if (rankText == null) return false;
            try {
                int rank = Integer.parseInt(rankText.replaceAll("[^0-9]", ""));
                if (rank < 1 || rank > 10) return false;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    public boolean allCardsHaveReasoning() {
        for (WebElement card : getActivityCards()) {
            String reasoning = getChildText(card, "activity-reasoning");
            if (reasoning == null || reasoning.trim().isEmpty()) return false;
        }
        return true;
    }

    public boolean allCardsHaveValidActivityType() {
        for (WebElement card : getActivityCards()) {
            String activity = getChildText(card, "activity-name");
            if (activity == null || !VALID_ACTIVITIES.contains(activity)) return false;
        }
        return true;
    }

    // helper to get text from a child element inside a card
    private String getChildText(WebElement parent, String contentDesc) {
        try {
            return parent.findElement(
                    By.xpath(".//*[@content-desc='" + contentDesc + "']")).getText();
        } catch (Exception e) {
            return null;
        }
    }
}
