package org.runner;

import org.junit.runner.RunWith;
import org.reactivestreams.Publisher;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "./src/test/resources/Features/login.feature",
		glue = {"org.stepDefinition","org.hooks"},
		dryRun = false,                                                              //Treat undefined and pending steps as errors 
		snippets = SnippetType.CAMELCASE,                                            // Type of code snippets to be generated for undefined steps
		publish = true,                                                              // Publish the test results
		plugin = {"pretty","html:target2/output.html",                               // Plugins for reporting
				   "junit:target2/output.xml",
				   "json:target2/output.json"},
		monochrome = true                                                             // Produce monochrome output
		//tags = "@smoke"                                                             // Execute scenarios tagged with these tags
		
		)
public class TestRunner {
	

}




                                                                             
                                      
      