Feature: Validating User Login functionality 


  Scenario Outline: Login with valid credentials
    Given user sends login request with valid details "<username>" "<password>"
    When user calls "loginAPI" with "Post" http request
    Then user should receive 200 status code
    And response should contain jwttoken

  Examples:
    | username            | password    |
    | newtest@gmail.com   | test        |

    
   Scenario Outline: Login with Invalid credentials
    Given user sends login request with Invalid details "<username>" "<password>"
    When user calls "loginAPI" with "Post" http request
    Then user should receive 404 status code
    And login response should contain "<message>"

  Examples:
    | username            | password    |  message                            |
    | newest@gmail.com   | est  				| not found with newest@gmail.com ID 0 |

  
    
    