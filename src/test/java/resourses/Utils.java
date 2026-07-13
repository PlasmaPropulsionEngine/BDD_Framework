package resourses;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

	
public static RequestSpecification req;
	
	
	
public RequestSpecification requestSpecification() throws IOException
{
	
	if(req==null)
	{
		PrintStream printStream=new PrintStream(new FileOutputStream("log.txt"));
		
		req = new RequestSpecBuilder().setBaseUri(getGlobalDataProperties("baseUrl"))
				.addFilter( RequestLoggingFilter.logRequestTo(printStream))
				.addFilter(ResponseLoggingFilter.logResponseTo(printStream))
				.addFilter(new AllureRestAssured())
				.setContentType(ContentType.JSON).build();
				return req;	
		
		
	}
	return req;

	
	
}
	
//get the rest Base url from globaldata.proprties file

public String  getGlobalDataProperties(String key) throws IOException
{
		
	Properties prop=new Properties();	
	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\resourses\\globalData.properties");
	
	prop.load(fis);
	String property = prop.getProperty(key);
	return property;
}
	

//jsonPath resusable method

public String getJsonPath(Response response,String key)
{ 
	String asString = response.asString();
	
	JsonPath jp=new JsonPath(asString);
	 
	return jp.get(key).toString();
}

	
	
	
	
	
	
	
	
}
