package TestRunner;

import org.testng.annotations.DataProvider;

//import org.junit.runner.RunWith;
//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


/*
@RunWith(Cucumber.class)
@CucumberOptions(
		features=".//Features/DeleteEmployee.feature",
		glue="StepDefination",
		dryRun=false,
		monochrome=true,
		plugin= {"pretty" ,"html:target/OrangeHRM-report.html"}
		)
*/

//Replace JUnit with TestNG Runner
@CucumberOptions(
		features=".//Features",
		glue={"StepDefination","Hooks"},
		dryRun=false,
		monochrome=true,
		plugin= {"pretty" ,"html:target/OrangeHRM-report.html"}
		)
public class TestRun extends AbstractTestNGCucumberTests {
//Enable Parallel Execution
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
	    return super.scenarios();
	}
}


