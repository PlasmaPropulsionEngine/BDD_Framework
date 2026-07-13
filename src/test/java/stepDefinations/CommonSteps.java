package stepDefinations;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import resourses.APIResourses;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommonSteps {

	
	TestContext context;

	public CommonSteps(TestContext context) {
		this.context = context;
	}
	
	//logs
	   private static final Logger log = LogManager.getLogger(LoginStepDefination.class);	

	//common api and httpMethod step
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String httpMethod) {


		APIResourses apiResourses = APIResourses.valueOf(resource);
		String api = apiResourses.getResource();
		
        log.info("Api: {} -> {} | HttpMethod: {}", resource,api, httpMethod);

		context.setResponse(context.getRequest().when().request(httpMethod,api));
		
	}
	
	
	//common http method assertion method
	 @Then("user should receive {int} status code")
	    public void user_should_receive_status_code(int statusCode) {
		 
		 	log.info("Expected Status Code: {}", statusCode);
		    log.info("Actual Status Code: {}", context.getResponse().getStatusCode());
		 
	        assertEquals(statusCode, context.getResponse().getStatusCode());
	        
	    }
	
	
	
	
	
	
}
