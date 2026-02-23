
package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/feature/tags.feature", 
glue="stepdefenition" ,publish=true, tags="@tharun")

//publish =true -> basic report for cucumber
public class LoginRunner extends AbstractTestNGCucumberTests {

}
