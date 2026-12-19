package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ConfirmarAnulacion implements Task {

    public static ConfirmarAnulacion aceptar() {
        return instrumented(ConfirmarAnulacion.class);
    }

    @Override
    @Step("{0} acepta la confirmación de anulación")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(DetallePage.BOTON_ACEPTAR, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(DetallePage.BOTON_ACEPTAR)
        );
    }
}