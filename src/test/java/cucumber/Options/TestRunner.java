package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class )
@CucumberOptions(features ="src/test/java/features/login.feature"
		,plugin ={"html:target/cucumber.html","json:target/jsonReports/cucumber.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
				},
		
glue ={"stepDefinations","hooks","context"},monochrome = true)// glue packages 
public class TestRunner {

	
	
}
