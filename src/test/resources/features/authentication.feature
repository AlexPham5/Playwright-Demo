Feature: User Authentication
    As a user
    I want to login securely
    So that I can access the online marketplace

Scenario Outline: Successful Login
    Given the user is on the login screen
    When the user enters username "<username>"
    And the user enters password "<password>"
    And the user clicks the login button
    Then the user is redirected to the product homepage

    Examples:
    |username        |password       |
    |standard_user   |secret_sauce   |
    |problem_user    |secret_sauce   |

Scenario Outline: Invalid Login
    Given the user is on the login screen
    When the user enters username "<username>"
    And the user enters password "<password>"
    And the user clicks the login button
    Then a message indicates the credentials are invalid
    And the user remains on the login page

    Examples:
    |username        |password        |
    |standard_user   |wrong_password  |
    |wrong_user      |secret_sauce    |
    |wrong_user      |wrong_password  |