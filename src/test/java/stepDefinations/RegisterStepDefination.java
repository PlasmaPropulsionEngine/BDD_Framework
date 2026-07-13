package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hamcrest.Matchers.*;

import context.TestContext;
import hooks.LoginHook;

import java.io.IOException;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;
import net.datafaker.Faker;
import pojo_responses.RegisterResponse;
import resourses.APIResourses;
import resourses.TestDataBuild;
import resourses.Utils;
import static org.junit.Assert.*;


public class RegisterStepDefination  extends  Utils{

	
	TestContext context;

	
	TestDataBuild testDataBuild=new TestDataBuild();
	
	RegisterResponse rs;

	//constructor injection by cucumber
		public RegisterStepDefination(TestContext context)
		{	
			this.context = context;
		}

		private static final Logger log = LogManager.getLogger(RegisterStepDefination.class);
	
		Faker faker=new Faker();		
		
	@Given("user sends register request with valid details {string} {string} {string}")
	public void user_sends_register_request_with_valid_details(String email, String password, String name) throws IOException 
	{
		
		if(email.equalsIgnoreCase("faker"))
		{
			email=faker.internet().emailAddress();
		}
		log.info("E-mail address is {} ",email);

		context.setRequest(given().spec(requestSpecification())
		.body(testDataBuild.registerPayload(email, password, name)));
				
	}
	
	@Given("user sends register request with Invalid details {string} {string} {string}")
	public void user_sends_register_request_with_invalid_details(String email, String password, String name) throws IOException {
		context.setRequest(given().spec(requestSpecification())
				.body(testDataBuild.registerPayload(email, password, name)));
	}

	
	@When("user calls {string} with {string} httpMethod")
	public void user_calls_with_http_method(String resource, String httpMethod) 
	{
			APIResourses apiResourses = APIResourses.valueOf(resource);
			String api = apiResourses.getResource();
			context.setResponse(context.getRequest().when().post(api));
			rs=context.getResponse().as(RegisterResponse.class);
		
	}
	
	@Then("response should contain user id")
	public void response_should_contain_user_id() 
	{
			
		Integer user_id = rs.getUser_id();
		
		System.out.println("user id "+user_id);
		
	}
	
	@Then("response should contain {string}")
	public void response_should_contain(String errorMessage) {
	    
	 context.getResponse().as(RegisterResponse.class);

	String responseBody = context.getResponse().getBody().asString();
	
	System.out.println("+++++++"+responseBody);
	
	assertTrue(responseBody.contains(errorMessage));
	
		
	}

	
	
	
	
	
	
	
	
	
	
	
}
