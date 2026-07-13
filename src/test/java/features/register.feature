Feature: Validating User Registration


Scenario Outline: Register with valid details
		
    Given user sends register request with valid details "<email>" "<password>" "<name>"
    When  user calls "registerAPI" with "Post" httpMethod 
    Then user should receive 201 status code
    And response should contain user id


Examples:

	|email 	      				|password   	| name   |
	|faker   							|hongkong  	| karan	 |
	
	
	

Scenario Outline: Register with invalid details

    Given user sends register request with Invalid details "<email>" "<password>" "<name>"
    When  user calls "registerAPI" with "Post" httpMethod 
    Then 	user should receive 400 status code
    Then response should contain "<errorMessage>"
    
Examples:

|email            |password|name          | errorMessage                           |
|testqqe@gmail.com|we      |testname      |password must be between 3 to 12 charaters !!|		
|testgmail.com    |jhony   |jhoney        |invalid email                                |
|kiowa@gmail.com  |jhony   |jhoney        |Duplicate entry                              |
    
    
    
    
	