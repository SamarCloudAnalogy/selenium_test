package runner;

import io.cucumber.core.cli.Main;

public class CucumberRunner {
    public static void main(String[] args) {
        Main.main(new String[]{
            "--threads", "1",
            "--glue", "stepDefinition",                    // package containing step defs
            "src/test/resources/features",                 // path to your feature files
            "--plugin", "pretty",
            "--plugin", "html:target/cucumber-report.html" // generate HTML report
        });
    }
}
