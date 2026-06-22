package starter.steps;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Setup {
    @Before
    public void setTheStage() {
        WebDriverManager.chromedriver().setup(); // Descarga automáticamente la versión correcta
        WebDriver driver = new ChromeDriver();
        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Usuario").can(BrowseTheWeb.with(driver));
    }
}
