package resourses;

import pojo_requests.CategoryRequest;
import pojo_requests.LoginRequest;
import pojo_requests.PostRequest;
import pojo_requests.RegisterRequest;

public class TestDataBuild {

	
// register request	
public RegisterRequest registerPayload(String email,String password,String name)
{
	
	RegisterRequest registerRequest=new RegisterRequest();
	
	registerRequest.setEmail(email);
	registerRequest.setPassword(password);
	registerRequest.setName(name);
	return registerRequest;
}
	

//login request	
public LoginRequest loginRequest(String username,String password)
{
	LoginRequest loginRequest=new LoginRequest();
	loginRequest.setUsername(username);
	loginRequest.setPassword(password);
	return loginRequest;
		
}
	

//category request
public CategoryRequest categoryRequest(String category)
{
	
	CategoryRequest categoryRequest=new CategoryRequest();
	categoryRequest.setCategoryTitle(category);
	return categoryRequest;
}
	

//make post request
public PostRequest postPayload(String title,String content)
{
	PostRequest postRequest=new PostRequest();
	postRequest.setTitle(title);
	postRequest.setContent(content);
	return postRequest;
}
	
	
	
	
	
	
	
}
