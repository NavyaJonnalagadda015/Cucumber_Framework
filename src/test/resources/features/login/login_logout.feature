Feature: Local login and signup (local profiles only)
  Automation uses only local profiles from local-profiles.properties. No external/Amazon URLs.
  Every step logs a timestamp so you can follow execution clearly.

  @fullflow
  Scenario: Complete flow - Create, Login, Delete, Wrong credentials
    # CREATE
    Given I am on the local login page
    When I go to the signup page
    And I create an account using the signup local profile
    Then I should be redirected to the login page
    # LOGIN
    When I login with username "newuser" and password "newpass123" from local profiles
    Then I should be on the dashboard and see I am logged in
    # DELETE
    When I go to delete account page
    And I confirm account deletion
    Then I should see account deleted and redirected to login
    # WRONG CREDENTIALS
    When I login with invalid username "wronguser" and wrong password "wrongpass"
    Then I should see error message "Invalid username or password"
    And I should remain on the login page
    # LOGIN AGAIN (valid)
    When I login using the default local profile
    Then I should be on the dashboard and see I am logged in
    # LOGOUT
    And I sign out from the dashboard
    Then I should be back on the local login page

  @fullflow
  Scenario: Delete account flow - cancel
    Given I am on the local login page
    When I login using the default local profile
    Then I should be on the dashboard and see I am logged in
    When I go to delete account page
    And I cancel account deletion
    Then I should be back on the dashboard
    And I sign out from the dashboard
    Then I should be back on the local login page

  @smoke
  Scenario: Login with local profile
    Given I am on the local login page
    When I login using the default local profile
    Then I should be on the dashboard and see I am logged in
    And I sign out from the dashboard
    Then I should be back on the local login page

  @regression
  Scenario: Create account (signup) with local profile
    Given I am on the local login page
    When I go to the signup page
    And I create an account using the signup local profile
    Then I should be redirected to the login page

  @regression
  Scenario Outline: Login after signup using local profile
    Given I am on the local login page
    When I login with username "<username>" and password "<password>" from local profiles
    Then I should be on the dashboard and see I am logged in

    Examples:
      | username  | password    |
      | navya     | testpass123 |
      | newuser   | newpass123  |

  @negative`
  Scenario: Login with wrong password should fail
    Given I am on the local login page
    When I login with invalid username "testuser" and wrong password "wrongpass"
    Then I should see error message "Invalid username or password"
    And I should remain on the login page

  @negative
  Scenario: Login with invalid username should fail
    Given I am on the local login page
    When I login with invalid username "invaliduser" and wrong password "testpass123"
    Then I should see error message "Invalid username or password"
    And I should remain on the login page

  @negative
  Scenario: Login with empty credentials should show validation error
    Given I am on the local login page
    When I login with invalid username "" and wrong password ""
    Then I should see error message "Please enter username and password"
    And I should remain on the login page
