package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;
import utils.RetryAnalyzer;

@Test(retryAnalyzer = RetryAnalyzer.class)
@CucumberOptions(
        features  = "features",          // root-level features/ folder
        glue      = {"stepDefinations"},        // Hooks + step defs all in stepdefs
        plugin    = {
                "pretty",
                "html:target/cucumber-html-report.html",
                "json:target/cucumber-report.json"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}