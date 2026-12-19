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

public class RegistrarDestinatario implements Task {

    private final String destinatario;
    private final String dni;
    private final String celular;
    private final String direccion;

    public RegistrarDestinatario(
            String destinatario, String dni, String celular, String direccion) {
        this.destinatario = destinatario;
        this.dni = dni;
        this.celular = celular;
        this.direccion = direccion;
    }

    public static RegistrarDestinatario conDatos(
            String destinatario, String dni, String celular, String direccion) {
        return instrumented(
                RegistrarDestinatario.class,
                destinatario, dni, celular, direccion
        );
    }

    @Override
    @Step("{0} registra los datos del destinatario")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.DESTINATARIO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(destinatario).into(RegistrarPage.DESTINATARIO),
                Enter.theValue(dni).into(RegistrarPage.DNI),
                Enter.theValue(celular).into(RegistrarPage.CELULAR),

                Click.on(RegistrarPage.ENTREGA_DOMICILIO),

                WaitUntil.the(RegistrarPage.DIRECCION, isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(direccion).into(RegistrarPage.DIRECCION),

                Click.on(RegistrarPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistrarPage.CUPON, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}