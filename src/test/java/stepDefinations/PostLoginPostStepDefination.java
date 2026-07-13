package stepDefinations;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;
import pojo_requests.CategoryRequest;
import pojo_responses.CategoryResponse;
import pojo_responses.PostResponse;
import resourses.TestDataBuild;
import resourses.Utils;

public class PostLoginPostStepDefination extends Utils{

	
	TestContext context;
	
	TestDataBuild testDataBuild=new TestDataBuild();
	
	//category response
	CategoryResponse categoryResponse=new CategoryResponse();
	
	//post response
	PostResponse postResponse=new PostResponse();
	
	public PostLoginPostStepDefination(TestContext context) {
		this.context = context;
	}
	
	
	//create category of post
	@Given("user is loged in and category is selected from dropdown {string}")
	public void user_is_loged_in_and_category_is_selected_from_dropdown(String category) throws IOException {
    
		String  jwt = context.getScenarioContext().getContext("jwtToken").toString();
		
		context.setRequest(given().spec(requestSpecification()).header("Authorization","Bearer "+jwt).
			body(testDataBuild.categoryRequest(category)));
		
	}
	
	//category resp
	@Then("response contains categoryId")
	public void response_contains_category_id() {
    
		   context.getScenarioContext().getContext("jwtToken");
		   
		 categoryResponse= context.getResponse().as(CategoryResponse.class);
		 context.getScenarioContext().setContext("categoryId",categoryResponse.getCid());
	}
	
	
	//create post or blog after user login 
	
	@Given("user is loged in and post is created with {string} {string}")
	public void user_is_loged_in_and_post_is_created_with(String title, String content) throws IOException {
   
		 Object object = context.getScenarioContext().getContext("jwtToken");
         String jwt = object.toString();
         
         Object useridcotx = context.getScenarioContext().getContext("userId");
         int userId=(Integer)useridcotx;
         		
         Object categoryIdcotx = context.getScenarioContext().getContext("categoryId");
         int categoryId=(Integer)categoryIdcotx;
         
		context.setRequest(given().spec(requestSpecification()).pathParam("userId",userId)
			.pathParam("categoryId",categoryId).header("Authorization","Bearer "+jwt).
			body(testDataBuild.postPayload(title, content)));
		
	}
	@Then("response contains postId")
	public void response_contains_post_id() {
    
		 postResponse= context.getResponse().as(PostResponse.class);	
		context.getScenarioContext().setContext("postId",postResponse.getPid());
		System.out.println(postResponse.getPid());
		 assertTrue(postResponse.getPid()!=0);
	}


@Given("user is logged in and post is already created")
public void user_is_logged_in_and_post_is_already_created() throws IOException {

	Object context2 = context.getScenarioContext().getContext("postId");
	int postId=(Integer)context2;
	
	context.setRequest(given().spec(requestSpecification()).pathParam("postId",postId));
	
}


	
	@Then("postId should be same in Response")
	public void post_id_should_be_same_in_response() {

		postResponse= context.getResponse().as(PostResponse.class);	
		
		context.getScenarioContext().setContext("postId",postResponse.getPid());
		
		Response response = context.getResponse();
		JsonPath jp = response.jsonPath();
		int actual = jp.getInt("pid");
		
	assertEquals(actual,context.getScenarioContext().getContext("postId"));
	}	
	
	
	

@Given("user is logged in and update post data {string} {string}")
public void user_is_logged_in_and_update_post_data(String title, String content) throws IOException {
    
	String  jwt = context.getScenarioContext().getContext("jwtToken").toString();
	Object postIdCx = context.getScenarioContext().getContext("postId");
	int postId=(Integer)postIdCx;	
					
	context.setRequest(given().spec(requestSpecification()).header("Authorization","Bearer "+jwt)
		.pathParam("postId", postId).body(testDataBuild.postPayload(title, content)));
	
	
}

@Then("title in the response should same as updated {string}")
public void title_in_the_response_should_same_as_updated(String title) {

Response response = context.getResponse();

JsonPath jp = response.jsonPath();
String actualTitle = jp.get("title");

assertEquals(actualTitle,title);
		
}
	
	

@Given("user is logged in and postId path parameter is added")
public void user_is_logged_in_and_post_id_path_parameter_is_added() throws IOException {

	String  jwt = context.getScenarioContext().getContext("jwtToken").toString();
	Object postIdCx = context.getScenarioContext().getContext("postId");
	int postId=(Integer)postIdCx;	
					
	context.setRequest(given().spec(requestSpecification()).header("Authorization","Bearer "+jwt)
		.pathParam("postId", postId));
		
}

@Then("message in the response should same as {string}")
public void message_in_the_response_should_same_as(String expectedMessage) {

Response response = context.getResponse();

JsonPath jp = response.jsonPath();
	
String actualMessage = jp.get("message");
assertEquals(actualMessage,expectedMessage);
	
}



@Given("user is logged in and post is already created and image file is added")
public void user_is_logged_in_and_post_is_already_created_and_image_file_is_added() throws IOException {

	String  jwt = context.getScenarioContext().getContext("jwtToken").toString();
	Object postIdCx = context.getScenarioContext().getContext("postId");
	int postId=(Integer)postIdCx;
	

	RequestSpecification addimage = new RequestSpecBuilder().setBaseUri("http://localhost:9092")
	.addHeader("authorization","Bearer "+jwt).build();	
	context.setRequest(given().spec(addimage.multiPart("image",new File(System.getProperty("user.dir")+"\\imageUpload\\monomicro.jpeg")))
	.pathParam("postId",postId));
	
}

@Then("imagename contains in response")
public void imagename_contains_in_response() {
 
	Response response = context.getResponse();
	JsonPath jp = response.jsonPath();		
	String actualMessage = jp.get("imagename");
	assertTrue(actualMessage.endsWith(".jpeg"));	
	
}









	
	
	
	
	
}
