Feature: Valid range for lucky number generation
  Scenario: Generate a lucky number with the given range
    Given the range is from <from> to <to>
    When I want to get a lucky number
    Then an IllegalArgumentException should be thrown with message "<exception>"

    Examples: Invalid range for lucky number generation
      |from |to |exception                                                                                      |
      |10   |1  |Value of the to (1) parameter must be equal or greater than value of the from (10) parameter   |
      |120  |100|Value of the to (100) parameter must be equal or greater than value of the from (120) parameter|
      |25   |15 |Value of the to (15) parameter must be equal or greater than value of the from (25) parameter  |

    Examples: Zero used in the parameters
      |from |to |exception                                      |
      |0    |15 |Values of parameters must be greater than zero |
      |1    |0  |Values of parameters must be greater than zero |
