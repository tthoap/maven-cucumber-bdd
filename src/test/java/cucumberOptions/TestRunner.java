package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/java/features", // Location of your feature files
        glue = "stepDefinitions",      // Package where your step definitions are located
        monochrome = true,
        plugin = {"pretty", "html:target/site/cucumber-report-default", "json:target/site/cucumber.json"},// Reporting options
        snippets =  CucumberOptions.SnippetType.CAMELCASE,
        tags ="@multiple_param"
)
public class TestRunner extends AbstractTestNGCucumberTests
{
    // This class is empty because it serves as an entry point for JUnit to run Cucumber tests
}

