package runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/sauceLogin.feature",
        glue = "stepdefinitions",
        tags = "@regresion"
)
public class SauceRunner {
}