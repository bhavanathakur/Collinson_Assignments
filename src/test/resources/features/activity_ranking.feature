Feature: Activity Ranking - City Search with Weather Forecast

  # ── Search & Autocomplete ────────────────────────────────────────────────

  Scenario: User searches a city and sees 7-day activity ranking
    Given the app is open on the search screen
    When the user types "London" in the city search field
    And selects "London" from the autocomplete suggestions
    Then the activity ranking results should be displayed for 7 days

  Scenario: Autocomplete shows suggestions as user types
    Given the app is open on the search screen
    When the user types "Mum" in the city search field
    Then autocomplete suggestions should appear on screen

  Scenario: Autocomplete suggestions match the typed prefix
    Given the app is open on the search screen
    When the user types "Par" in the city search field
    Then each suggestion should contain "Par"

  Scenario: Minimum characters needed to trigger autocomplete
    Given the app is open on the search screen
    When the user types "L" in the city search field
    Then autocomplete suggestions should appear on screen

  Scenario: No results shown for invalid city input
    Given the app is open on the search screen
    When the user types "Xyzqwerty" in the city search field
    Then no autocomplete suggestions should appear

  Scenario: Special characters do not crash the search
    Given the app is open on the search screen
    When the user types "!@#$" in the city search field
    Then no autocomplete suggestions should appear

  Scenario: Clearing the search field dismisses autocomplete
    Given the app is open on the search screen
    When the user types "Tokyo" in the city search field
    And autocomplete suggestions are visible
    And the user clears the search field
    Then no autocomplete suggestions should appear

  # ── Results Validation ───────────────────────────────────────────────────

  Scenario: Each activity card shows a date
    Given the app is open on the search screen
    When the user types "Sydney" in the city search field
    And selects "Sydney" from the autocomplete suggestions
    Then every activity card should have a date displayed

  Scenario: Each activity card shows a valid rank between 1 and 10
    Given the app is open on the search screen
    When the user types "Sydney" in the city search field
    And selects "Sydney" from the autocomplete suggestions
    Then every activity card should show a rank between 1 and 10

  Scenario: Each activity card shows a weather reasoning text
    Given the app is open on the search screen
    When the user types "Sydney" in the city search field
    And selects "Sydney" from the autocomplete suggestions
    Then every activity card should have a reasoning text

  Scenario: Activity type shown is from the supported list
    Given the app is open on the search screen
    When the user types "Sydney" in the city search field
    And selects "Sydney" from the autocomplete suggestions
    Then every activity card should show a valid activity type

  Scenario: Loading indicator appears while results are fetching
    Given the app is open on the search screen
    When the user types "Rome" in the city search field
    And selects "Rome" from the autocomplete suggestions
    Then a loading indicator should be visible

  # ── Error & Edge Cases ───────────────────────────────────────────────────

  Scenario: API error is handled gracefully
    Given the app is open on the search screen
    When the user types "Berlin" in the city search field
    And selects "Berlin" from the autocomplete suggestions
    Then an error message should be displayed to the user

  Scenario: Retry button is visible when API fails
    Given the app is open on the search screen
    When the user types "Berlin" in the city search field
    And selects "Berlin" from the autocomplete suggestions
    And an error message should be displayed to the user
    Then a retry button should be visible

  Scenario: User can search again after an error
    Given the app is open on the search screen
    When the user types "Berlin" in the city search field
    And selects "Berlin" from the autocomplete suggestions
    And an error message should be displayed to the user
    And the user taps the retry button
    Then the activity ranking results should be displayed for 7 days

  # ── Multiple Cities via Scenario Outline ─────────────────────────────────

  Scenario Outline: Activity ranking loads for multiple cities
    Given the app is open on the search screen
    When the user types "<searchText>" in the city search field
    And selects "<city>" from the autocomplete suggestions
    Then the activity ranking results should be displayed for 7 days

    Examples:
      | searchText | city      |
      | Tok        | Tokyo     |
      | Par        | Paris     |
      | Dub        | Dubai     |
      | Syd        | Sydney    |
      | New        | New York  |

  # ── Android Specific ─────────────────────────────────────────────────────

  Scenario: Android back button dismisses autocomplete
    Given the app is open on the search screen
    When the user types "New" in the city search field
    And autocomplete suggestions are visible
    And the user presses the back button
    Then no autocomplete suggestions should appear
    And the search field should still contain "New"

