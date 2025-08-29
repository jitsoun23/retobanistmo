package pa.pruebabanistmo.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class DefMapeo {


    public static final Target BCOOKIES = Target.the("Hacer click en productos y servicios")
            .locatedBy("//button[@class=\"btn-aceptar-cookies\"]\n");
    public static final Target BPRODSERV = Target.the("Hacer click en productos y servicios")
            .locatedBy("//a[@class=\"dropdown-toggle\"]\n");
    public static final Target BDEPOSITOS = Target.the("Hacer click en depósitos")
            .locatedBy("(//a[@href=\"/wps/portal/banistmo/empresas/productos-y-servicios/depositos\"])[1]");

    public static final Target BCAHORROCOM = Target.the("Hacer click en Cuenta de ahorro comercial")
            .locatedBy("(//a[@href=\"/wps/portal/banistmo/empresas/productos-y-servicios/depositos/cuenta-de-ahorro-comercial\"])[1]");

    public static final Target BDOCUMENTOS = Target.the("Hacer click documentos ")
            .locatedBy("(//a[@href=\"#tab5\"])[1]");

    public static final Target DPDF = Target.the("clic en el documento que deseamos visualizar")
            .locatedBy("//a[@href=\"/wps/wcm/connect/www.banistmo.com11237/204b6755-0ad5-45a0-935b-e66a7974b5e3/CONTRATO-UNICO-OCT-2022.pdf?MOD=AJPERES&CVID=ofNYZuj\"]");



}
