package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target CODIGO_RASTREO = Target.the("campo de código de rastreo")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target BOTON_RASTREAR = Target.the("botón rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target BOTON_ENVIAR = Target.the("botón enviar paquete")
            .located(AppiumBy.id("btn_enviar"));
}