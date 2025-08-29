package pa.pruebabanistmo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static pa.pruebabanistmo.utils.URL.URLPAGINA;

public class EntrarPagina implements Task {
    public static EntrarPagina entrarPagina(){
        return Tasks.instrumented(EntrarPagina.class);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(URLPAGINA));

    }
}
