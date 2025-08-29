package pa.pruebabanistmo.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import pa.pruebabanistmo.questions.ValidarDocumento;
import pa.pruebabanistmo.tasks.EntrarPagina;
import pa.pruebabanistmo.tasks.MapeoBot;

public class BanistmoStepdefinitions {

    @Before
    public void setUp(){
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActor("Jurgen");
    }
    @Dado("ingreso a la pagina web de banistmo")
    public void ingresoALaPaginaWebDeBanistmo() {

        OnStage.theActor("Jurgen").wasAbleTo(EntrarPagina.entrarPagina());

    }
    @Cuando("accedo a la sección de Cuenta de ahorro comercial")
    public void accedoALaSecciónDeCuentaDeAhorroComercial() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                MapeoBot.mapeoBot() );

    }
    @Entonces("verifico que el documento sea el correcto")
    public void verificoQueElDocumentoSeaElCorrecto() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarDocumento.toThe()));


    }

    }

