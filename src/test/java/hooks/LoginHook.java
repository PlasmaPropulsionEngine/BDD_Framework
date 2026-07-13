package hooks;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import stepDefinations.CommonSteps;
import stepDefinations.LoginStepDefination;


public class LoginHook {

	
	TestContext context;
	
	
	public LoginHook(TestContext context) {
	
		this.context = context;
	}

	  private static final Logger log = LogManager.getLogger(LoginHook.class);
	  
	  
	@Before(value="@auth",order=1)	
	public void beforeSenario(Scenario scenario) throws IOException
	{
	    log.info("-----------------------------------------------------------------------");

		log.info("START SCENARIO: {}", scenario.getName());
		
		System.out.println("i am hook");
		
		LoginStepDefination loginStepDefination=new LoginStepDefination(context);
		CommonSteps commonSteps=new CommonSteps(context);
		
		loginStepDefination.user_sends_login_request_with_valid_details("newtest@gmail.com","test");
		
		commonSteps.user_calls_with_http_request("loginAPI","Post");
		
		loginStepDefination.response_should_contain_jwttoken();
	
		
	}
	
	
	  	@After
	    public void afterScenario(Scenario scenario) {
		  
	        log.info("END SCENARIO: {} | STATUS: {}", scenario.getName(), scenario.getStatus());
		    log.info("-----------------------------------------------------------------------");

	    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
