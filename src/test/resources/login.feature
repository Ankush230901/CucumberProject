Feature: Sauce Login Page
 
  Background:
    Given user is on the login page
@Completed
  Scenario Outline: Successfully Login Functionality
    When entering valid username "<username>" and password "<password>"
    Then dashboard page should be displayed
 
    Examples:
      | username        | password |
      | standard_user   | secret_sauce |
      | locked_out_user | secret_sauce |
      | problem_user    | secret_sauce |

  Scenario: Login Functionality
    When enter invalid credentials "<username>" and "<password>"
    Then dashboard page should not be displayed
 
    Examples:
      | username     | password |
      | testuser     | user |
      | admin        | admin123 |
      | problem_user | secret_sauce |