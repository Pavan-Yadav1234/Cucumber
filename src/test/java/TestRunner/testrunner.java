package TestRunner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(
features= "C:\\Users\\LVST\\eclipse-workspace\\SwagLabsCucumber\\Cucumber\\SwagLabs.feature",
//features= ".//Feature//Login.feature",
glue= {"Steps"},
plugin= {"pretty",
"html:Reports/myreports.html",
"html:Reports/myreports.json",
//"rerun:target/rerun.txt",
},
dryRun=false,
monochrome=true
//tags="@Sanity"
)
public class testrunner {

}
