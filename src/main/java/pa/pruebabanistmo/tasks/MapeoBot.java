package pa.pruebabanistmo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import pa.pruebabanistmo.interactions.EntrarVentanaPdf;
import pa.pruebabanistmo.userinterface.DefMapeo;

public class MapeoBot implements Task {
    public static MapeoBot mapeoBot(){
        return Tasks.instrumented(MapeoBot.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DefMapeo.BCOOKIES),
                Click.on(DefMapeo.BPRODSERV),
                Click.on(DefMapeo.BDEPOSITOS),
                Scroll.to(DefMapeo.BCAHORROCOM),
                Click.on(DefMapeo.BCAHORROCOM),
                Scroll.to(DefMapeo.BCAHORROCOM),
                Click.on(DefMapeo.BDOCUMENTOS),
                Click.on(DefMapeo.DPDF),
                EntrarVentanaPdf.ahora()


        );

    }
}
