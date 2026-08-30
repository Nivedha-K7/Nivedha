package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags = "", features = {"resources/feature/APIDemo.feature"}, glue = {"stepDefinitions"},
        plugin = {"html:target/cucumber-reports.html"})
public class CucumberRunnerTests extends AbstractTestNGCucumberTests {

}