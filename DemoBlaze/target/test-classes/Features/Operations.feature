@DemoBlaze
Feature: DemoBlaze operations

Background:
Given user launches browser and opens demoblaze website

@Cart
Scenario: Login and Add Items into the Cart
When user logs into the application
And user adds product to cart
Then user logout

@Order
Scenario: Login and proceed to checkout
When user logs into the application
And user removes item from cart
And user places order
Then user logout