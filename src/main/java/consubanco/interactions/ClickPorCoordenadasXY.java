package consubanco.interactions;



import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import org.openqa.selenium.WebDriver;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getProxiedDriver;

public class ClickPorCoordenadasXY implements Interaction {

    private final int x;
    private final int y;

    public ClickPorCoordenadasXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static ClickPorCoordenadasXY ir(int x, int y) {
        return Tasks.instrumented(ClickPorCoordenadasXY.class, x, y);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = getProxiedDriver();
        AndroidDriver androidDriver = (AndroidDriver) driver;
        new TouchAction<>((PerformsTouchActions) driver)
                .tap(PointOption.point(x, y))
                .perform();
    }
}
