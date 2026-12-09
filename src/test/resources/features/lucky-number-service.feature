Feature: Valid range for lucky number generation
  Scenario: Generate a lucky number with the given range
    Given the range is from 10 to 100
    When I want to get a lucky number
    Then a lucky number within the range is generated
