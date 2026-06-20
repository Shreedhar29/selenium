#Feature: Login Functionality
#
#  Scenario Outline: verify login functionality
#
#    Given user is Login Page
#    When user enters the "<username>" and "<password>"
#    Then it should navigate to homepage or "<message>" should appear
#
#    Examples:
#      | username | password | message             |
#      | Admin    | admin123 | success             |
#      | dndjn    | ssnjs343 | Invalid credentials |