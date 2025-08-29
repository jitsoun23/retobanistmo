package pa.pruebabanistmo.questions;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidarDocumento implements Question <Boolean> {


    public static ValidarDocumento toThe() {
        return new ValidarDocumento();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String tituloEsperado = "CONTRATO-UNICO-OCT-2022.pdf";
        String documentoUrl = Serenity.getWebdriverManager().getCurrentDriver().getCurrentUrl();
        System.out.println("Direccion del url:  " + documentoUrl);
        return documentoUrl.contains(tituloEsperado);

    }
}
