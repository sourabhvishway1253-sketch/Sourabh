package RunnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="./src/test/java/features",glue="stepDefination", dryRun = false, plugin= {"pretty","html:target/cucumber.html/"})
public class TestNgRunner extends AbstractTestNGCucumberTests{

}
