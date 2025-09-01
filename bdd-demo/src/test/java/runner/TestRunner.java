package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",  // ✅ Path to your .feature file(s)
    glue = "stepDefinition",                   // ✅ Package where your step definitions are
    plugin = {
        "pretty",                              // Neat console output
        "html:target/cucumber-report.html",    // HTML report
        "json:target/cucumber.json"            // JSON report
    },
    monochrome = true                          // Removes weird characters in console
    // tags = "@SmokeTest"                     // Optional: filter by tag
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
