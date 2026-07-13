Feature: Validating dashboard Posts functionality 

  Scenario: Get all posts pre-login Test
    Given user on main dashbord page
    When user calls "getAllPostsAPI" with "Get" http request
    Then user should receive 200 status code
    And  "pageSize" should be "3"
    
		
		
Scenario Outline: Search post pre-login test
  Given the user is on the main dashboard page and enters "<keyword>" in the search field and clicks the Search button
  When user calls "searchPostAPI" with "Get" http request
  Then user should receive 200 status code
  And the title in the post response should start with "<keyword>"

Examples:
  | keyword    |
  | test |
   
   
       
Scenario Outline: Search post using category drop down pre-login test
  Given the user is on the main dashboard page and select drop down category as "<category>"
  When user calls "selectCategoryPostAPI" with "Get" http request
  Then user should receive 200 status code
  And the category in the post response should same as selected "<category>"

Examples:
  | category    |
  | technology 				|    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    