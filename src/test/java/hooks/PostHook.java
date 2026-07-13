package hooks;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import context.TestContext;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import stepDefinations.CommonSteps;
import stepDefinations.PostLoginPostStepDefination;

public class PostHook {

	
	
	TestContext context;
	
	
	public PostHook(TestContext context) {
	
		this.context = context;
	}

	  private static final Logger log = LogManager.getLogger(PostHook.class);
	  
	  
	@Before( value="@postneeded",order=3)	
	public void beforeSenario(Scenario scenario) throws IOException
	{
	    log.info("-----------------------------------------------------------------------");

		log.info("START SCENARIO: {}", scenario.getName());
		
		System.out.println("i am hook");
		
		PostLoginPostStepDefination postLoginPostStepDefination=new PostLoginPostStepDefination(context);
		CommonSteps commonSteps=new CommonSteps(context);
		
		postLoginPostStepDefination.user_is_loged_in_and_post_is_created_with("title","content");
		
		commonSteps.user_calls_with_http_request("createBlogAPI","Post");
		
		postLoginPostStepDefination.response_contains_post_id();
	
		
	}
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
