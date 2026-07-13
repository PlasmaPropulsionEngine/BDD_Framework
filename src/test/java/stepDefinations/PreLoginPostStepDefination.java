package stepDefinations;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import resourses.TestDataBuild;
import resourses.Utils;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.io.Reader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class PreLoginPostStepDefination extends  Utils{

	
	TestContext context;
	
	
	TestDataBuild testDataBuild=new TestDataBuild();
	

	public PreLoginPostStepDefination(TestContext context) {
		this.context = context;
	}


	   private static final Logger log = LogManager.getLogger(PreLoginPostStepDefination.class);	


	@Given("user on main dashbord page")
	public void user_on_main_dashbord_page() throws IOException {
	
		context.setRequest(given().spec(requestSpecification()));
		
			
	}

	
	@Then("{string} should be {string}")
	public void should_be(String pageSize, String size) {

		Response response = context.getResponse();
		
		String actualSize = getJsonPath(response,pageSize);
		
		System.out.println(actualSize+" "+ size);
		
		assertEquals(actualSize,size);
		
	log.info("Actual size {} and Expected size {}",actualSize,size);
	
	}

	
	

	@Given("the user is on the main dashboard page and enters {string} in the search field and clicks the Search button")
	public void the_user_is_on_the_main_dashboard_page_and_enters_in_the_search_field_and_clicks_the_search_button(String keyword) throws IOException {

		context.setRequest(given().spec(requestSpecification()).pathParam("keyword", keyword));

	}

	@Then("the title in the post response should start with {string}")
	public void the_title_in_the_post_response_should_start_with(String keyword) {
			
		Response response = context.getResponse();
		
		JsonPath jp = response.jsonPath();

		String actualTitle = jp.getString("[0].title");

	 assertTrue(actualTitle.contains(keyword));
	
	log.info("Searched title {} contains in Title field:  {}",keyword,actualTitle);

	}
	
	
	@Given("the user is on the main dashboard page and select drop down category as {string}")
	public void the_user_is_on_the_main_dashboard_page_and_select_drop_down_category_as(String categoryName) throws IOException {

		context.setRequest(given(requestSpecification()).queryParam("categoryName",categoryName));
		
		
	}
	
	@Then("the category in the post response should same as selected {string}")
	public void the_category_in_the_post_response_should_same_as_selected(String expectedCategory) {


		Response response = context.getResponse();
		
			JsonPath jp = response.jsonPath();
			
			  String actualCategory = jp.getString("content[0].category.categoryTitle");
			  
			
				 assertTrue(actualCategory.equalsIgnoreCase(expectedCategory));
					
			log.info("Searched Category {} Response contains in categoryTitle field:  {}",expectedCategory,actualCategory);
		
		
	}	
	
	
	
	
	
	
	
	
}
