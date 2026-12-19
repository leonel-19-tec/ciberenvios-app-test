package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarPaquete implements Task {

    private final String destino;
    private final String peso;
    private final String servicio;

    public RegistrarPaquete(String destino, String peso, String servicio) {
        this.destino = destino;
        this.peso = peso;
        this.servicio = servicio;
    }

    public static RegistrarPaquete conDatos(
            String destino, String peso, String servicio) {
        return instrumented(
                RegistrarPaquete.class, destino, peso, servicio
        );
    }

    @Override
    @Step("{0} registra los datos del paquete")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(InicioPage.BOTON_ENVIAR, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(InicioPage.BOTON_ENVIAR),

                WaitUntil.the(RegistrarPage.DESTINO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(RegistrarPage.DESTINO),

                WaitUntil.the(RegistrarPage.DESTINO_CUSCO, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(RegistrarPage.DESTINO_CUSCO),

                Enter.theValue(peso).into(RegistrarPage.PESO),

                Click.on(servicio.equalsIgnoreCase("Exprés")
                        ? RegistrarPage.SERVICIO_EXPRES
                        : RegistrarPage.SERVICIO_ESTANDAR),

                Click.on(RegistrarPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistrarPage.DESTINATARIO, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}