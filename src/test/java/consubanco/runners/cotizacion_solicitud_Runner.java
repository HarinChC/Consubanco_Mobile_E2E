package consubanco.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/cotizacion_solicitud.feature",
        glue = "consubanco.stepDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class cotizacion_solicitud_Runner {
}