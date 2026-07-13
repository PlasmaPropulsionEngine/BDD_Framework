Feature: Validating Post creation module - after Login functionality 	

# First Create Category of Post	Before @auth login hook runs
	@auth
	Scenario Outline: Create category of post  	
		Given user is loged in and category is selected from dropdown "<category>"
		When user calls "createCategoryAPI" with "Post" http request
		Then user should receive 201 status code
		Then response contains categoryId
	
	Examples:
	|category|	    
	|Technology|
	

# For Creating Post categoryId needed, first logs in create category then post 	
	@auth @categoryneeded
	Scenario Outline: Create post  
	Given user is loged in and post is created with "<title>" "<content>"
	When user calls "createBlogAPI" with "Post" http request
	Then user should receive 201 status code
	Then response contains postId
	
	
Examples:
|title           |content|
|machine learning|Rust is a general-purpose programming language emphasizing performance, type safety, and concurrency. It enforces memory safety, meaning that all references point to valid memory|
	

# For Getting Post ,categoryId needed, first logs in create category then post then calls get post api	
	@auth @categoryneeded @postneeded
	Scenario: Get Single post by logged user
		Given user is logged in and post is already created 
 		When user calls "getSinglePostAPI" with "Get" http request
 		Then user should receive 200 status code
 		And postId should be same in Response 
 
 

# For Update Post user->logs in, create category Id ,Post created postId,-> call Update Post api   	
	@auth @categoryneeded @postneeded
	Scenario Outline: Update post by logged user
		Given user is logged in and update post data "<title>" "<content>"
 		When user calls "updatePostAPI" with "Put" http request
 		Then user should receive 200 status code
 		And title in the response should same as updated "<title>" 

	
Examples:
|title      |content|
|updated    | updated|




# For Add image to Post ,categoryId needed, first logs in and create category then post then calls add image api	
	@auth @categoryneeded @postneeded
	Scenario: Add image to post by logged user
		Given user is logged in and post is already created and image file is added 
 		When user calls "uploadImageAPI" with "Post" http request
 		Then user should receive 200 status code
 		And imagename contains in response  
 
 
	
# For Delete Post user->logs in, create category Id ,Post created postId,-> call Delete Post api   	
	@auth @categoryneeded @postneeded
	Scenario Outline: Delete post by logged user
		Given user is logged in and postId path parameter is added
 		When user calls "deletePostAPI" with "Delete" http request
 		Then user should receive 200 status code
 		And message in the response should same as "Post deleted succesfully!" 


