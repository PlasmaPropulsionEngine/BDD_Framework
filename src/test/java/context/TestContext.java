package context;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TestContext {

    private RequestSpecification request;
    private Response response;
    
    private ScenarioContext scenarioContext;
    
     
	public TestContext() 
	{
		this.scenarioContext=new ScenarioContext();
	}
		
	public ScenarioContext getScenarioContext() {
		return scenarioContext;
	}
	public void setScenarioContext(ScenarioContext scenarioContext) {
		this.scenarioContext = scenarioContext;
	}
	public RequestSpecification getRequest() {
		return request;
	}
	public void setRequest(RequestSpecification request) {
		this.request = request;
	}
	public Response getResponse() {
		return response;
	}
	public void setResponse(Response response) {
		this.response = response;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
