Feature: Valid range for lucky number generation
  Scenario: Generate a lucky number with the given range
    Given the range is from <from> to <to>
    When I want to get a lucky number
    Then a lucky number within the range is generated

    Examples:

      |from |to |
      |10   |100|
      |20   |120|
      |5    |15 |
