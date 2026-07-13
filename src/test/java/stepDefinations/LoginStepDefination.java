package stepDefinations;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo_responses.LoginResponse;
import pojo_responses.RegisterResponse;
import resourses.APIResourses;
import resourses.TestDataBuild;
import resourses.Utils;

public class LoginStepDefination extends Utils{

	TestContext context;
	
	
	TestDataBuild testDataBuild=new TestDataBuild();

	
	LoginResponse loginResponse;

	//constructor injection by cucumber
	public LoginStepDefination(TestContext context)
	{	
		this.context = context;
	}

//logs
	   private static final Logger log = LogManager.getLogger(LoginStepDefination.class);	
	
	
	@Given("user sends login request with valid details {string} {string}")
	public void user_sends_login_request_with_valid_details(String email, String password) throws IOException {

	    log.info("Login API started for user: {}", email);
	    
		// create request and store it in TestContext
        context.setRequest(given().spec(requestSpecification())   // from Utils
                .body(testDataBuild.loginRequest(email, password)));
					
	}
	
	@Given("user sends login request with Invalid details {string} {string}")
	public void user_sends_login_request_with_invalid_details(String email, String password) throws IOException {

	
	context.setRequest(given().spec(requestSpecification()).body(testDataBuild.loginRequest(email, password)));
	
	
	}



//	//common statement for login and register
//	@Then("user should receive {int} status code")
//	public void user_should_receive_status_code(int statusCode) {
//
//		//response.then().log().all().spec(resp).extract().response();
//				
//		assertEquals(context.getResponse().getStatusCode(),statusCode); 	 	
//		
//	}
	
	@Then("response should contain jwttoken")
	public void response_should_contain_jwttoken() {

	     // map response to LoginResponse
		 loginResponse = context.getResponse().as(LoginResponse.class);
		
		 // store jwtToken in ScenarioContext for future chained API calls
		 
		 context.getScenarioContext().setContext("jwtToken",loginResponse.getJwtToken());
		 context.getScenarioContext().setContext("userId",loginResponse.getUser_id());
		 Object context2 = context.getScenarioContext().getContext("jwtToken");
		assertTrue(loginResponse.getJwtToken()!=null);

		
	}	
	
	

@Then("login response should contain {string}")
public void login_response_should_contain(String message) {
    
	
	   Response response = context.getResponse();
	
	   String expected = getJsonPath(response,"message");
	
	   assertEquals(message.trim(),expected.trim());
}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
