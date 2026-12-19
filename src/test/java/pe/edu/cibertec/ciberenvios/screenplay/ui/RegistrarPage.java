package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarPage {

    // Primer paso: paquete
    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target DESTINO_CUSCO = Target.the("destino Cusco")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Cusco\")"
            ));

    public static final Target PESO = Target.the("peso del paquete")
            .located(AppiumBy.id("inp_peso"));

    public static final Target SERVICIO_EXPRES = Target.the("servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    // Segundo paso: destinatario
    public static final Target DESTINATARIO = Target.the("nombre del destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("DNI del destinatario")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("celular del destinatario")
            .located(AppiumBy.id("inp_celular"));

    public static final Target ENTREGA_DOMICILIO = Target.the("entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target DIRECCION = Target.the("dirección de entrega")
            .located(AppiumBy.id("inp_direccion"));

    // Tercer paso: pago
    public static final Target CUPON = Target.the("cupón de descuento")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BOTON_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target PAGO_YAPE = Target.the("método de pago Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target TOTAL = Target.the("total del envío")
            .located(AppiumBy.id("lbl_resumen_total"));

    // Botones
    public static final Target BOTON_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target BOTON_ACEPTAR = Target.the("botón aceptar confirmación")
            .located(AppiumBy.id("android:id/button1"));

    public static final Target SERVICIO_ESTANDAR = Target.the("servicio estándar")
            .located(AppiumBy.id("opc_estandar"));
}