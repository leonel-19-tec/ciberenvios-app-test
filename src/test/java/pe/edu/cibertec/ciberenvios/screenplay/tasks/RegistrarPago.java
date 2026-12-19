package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarPago implements Task {

    private final String cupon;

    public RegistrarPago(String cupon) {
        this.cupon = cupon;
    }

    public static RegistrarPago conCupon(String cupon) {
        return instrumented(RegistrarPago.class, cupon);
    }

    @Override
    @Step("{0} registra el pago del envío")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.CUPON, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(cupon).into(RegistrarPage.CUPON),

                Click.on(RegistrarPage.BOTON_APLICAR),

                Click.on(RegistrarPage.PAGO_YAPE),

                Click.on(RegistrarPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistrarPage.BOTON_ACEPTAR, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(RegistrarPage.BOTON_ACEPTAR)
        );
    }
}