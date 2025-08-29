package pa.pruebabanistmo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class EntrarVentanaPdf implements Interaction {
    public static EntrarVentanaPdf ahora() {
        return new EntrarVentanaPdf();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        Set<String> ventanas = driver.getWindowHandles();
        List<String> listaVentanas = new ArrayList<>(ventanas);
        driver.switchTo().window(listaVentanas.get(listaVentanas.size() - 1));

    }
}
