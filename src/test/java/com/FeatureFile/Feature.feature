Feature: Demoweb shop sample application by tricentis

  Scenario Outline: Login with valid credentials
    Given User has navigated to login page
    When User clicks the login button
    And User enters "yaldhilipanm@kiaq.in " in username field
    And User  enters "yaldhilipan@98" in password field
    And User clicks the checkbox
    Then User clicks on login button

  Scenario: Product listing page functionality in demo web shop
    Given User navigates to category section
    And User should wait for the products to display
    Then User should capture all the products in category section

  Scenario: Sort Apparel & Shoes fuctionality in demo web shop
    Given User navigates to apparel & shoes section
    When User clicks the apparel & shoes menu
    And User selects "Price: Low to High" sort by in dropdown
    Then Product should be sorted in ascending alphabetical order

  Scenario: Display count Apparel & Shoes fuctionality in demo web shop
    Given User is on the apparel & shoes section
    When User selects " 4" from display dropdown
    Then Only 4 products should be displayed

  Scenario: View as grid in  Apparel & Shoes fuctionality in demo web shop
    Given User is on the apparel & shoes section
    When User selects  view as in dropdown
    Then Product should be displayed in list

  Scenario: Add to cart functionality in demo web shop
    Given User is on the apparel & shoes section
    When User clicks "Casual Golf Belt"
    When User clicks on "Add to cart"
    Then Product should be added to the shopping cart successfully is displayed
