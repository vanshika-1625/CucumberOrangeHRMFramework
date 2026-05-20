package Hooks;

import com.aventstack.extentreports.*;

import Utilities.ExtentManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class hooks {
	 ExtentReports extent = ExtentManager.getInstance();

	    ExtentTest test;

	    @Before
	    public void setup(Scenario scenario) {

	        test = extent.createTest(scenario.getName());

	        System.out.println("Scenario Name: " + scenario.getName());
	    }

	    @After
	    public void tearDown(Scenario scenario) {

	        if (scenario.isFailed()) {

	            test.fail("Test Failed");
	        }

	        extent.flush();
	    }
}
