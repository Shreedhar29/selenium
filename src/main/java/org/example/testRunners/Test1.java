package org.example.testRunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/main/resources/features"
,glue ={ "org.example.stepDefinations" ,
        "org.example.hooks"},
plugin = {
        "pretty",
        "html:target/cucumber.report.html",

})
    public class Test1 extends AbstractTestNGCucumberTests {
}
