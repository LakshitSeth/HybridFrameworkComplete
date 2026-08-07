@tag
Feature: Purchase the order from eCommerce website

  Background:
	Given I landed on eCommerce Website

	Scenario Outline: Positive test for submit order
	Given Logged in with username <Username> and password <Password>
	When I add products to cart
	And checkout products & submit order
	Then "THANKYOU FOR THE ORDER." message is displayed
	
	Examples:

  | Username                       | Password   |
  | tester.lakshitseth@gmail.com   | Tester@123 |
  | yoptester@gmail.com            | Tester@123 |

