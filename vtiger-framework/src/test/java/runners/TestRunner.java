package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
//		features = {"src/test/resources/features/login.feature", "src/test/resources/features/logout.feature"},
		features = "src/test/resources/features/opportunities",
		glue = "stepDefinitions"
//		tags = "@smoke"
	//	tags = "@smoke and @regression"
	)

public class TestRunner extends AbstractTestNGCucumberTests{
	
}
