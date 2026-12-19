package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class GuardarCodigoEnvio implements Task {

    public static GuardarCodigoEnvio yVolverAlInicio() {
        return instrumented(GuardarCodigoEnvio.class);
    }

    @Override
    @Step("{0} guarda el código del envío y vuelve al inicio")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible())
                        .forNoMoreThan(15).seconds()
        );

        String codigo = Constancia.codigo().answeredBy(actor);

        actor.remember("codigoEnvio", codigo);

        actor.attemptsTo(
                Click.on(ConstanciaPage.BOTON_IR_INICIO),

                WaitUntil.the(LoginPage.BIENVENIDA, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}