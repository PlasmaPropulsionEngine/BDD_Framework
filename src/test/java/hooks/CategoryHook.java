 package hooks;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import context.TestContext;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import stepDefinations.CommonSteps;
import stepDefinations.LoginStepDefination;
import stepDefinations.PostLoginPostStepDefination;

public class CategoryHook {

	
	TestContext context;
	
	
	public CategoryHook(TestContext context) {
	
		this.context = context;
	}

	  private static final Logger log = LogManager.getLogger(CategoryHook.class);
	  
	  
	@Before( value="@categoryneeded",order=2)	
	public void beforeSenario(Scenario scenario) throws IOException
	{
	    log.info("-----------------------------------------------------------------------");

		log.info("START SCENARIO: {}", scenario.getName());
		
		System.out.println("i am hook");
		
		PostLoginPostStepDefination postLoginPostStepDefination=new PostLoginPostStepDefination(context);
		CommonSteps commonSteps=new CommonSteps(context);
		
		postLoginPostStepDefination.user_is_loged_in_and_category_is_selected_from_dropdown("Technology");
		
		commonSteps.user_calls_with_http_request("createCategoryAPI","Post");
		
		postLoginPostStepDefination.response_contains_category_id();
	
		
	}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
