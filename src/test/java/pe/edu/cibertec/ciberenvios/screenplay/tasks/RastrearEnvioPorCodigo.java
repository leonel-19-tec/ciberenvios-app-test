package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioPorCodigo implements Task {

    private final String codigo;

    public RastrearEnvioPorCodigo(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvioPorCodigo conCodigo(String codigo) {
        return instrumented(RastrearEnvioPorCodigo.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío #codigo")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(InicioPage.CODIGO_RASTREO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(codigo).into(InicioPage.CODIGO_RASTREO),

                Click.on(InicioPage.BOTON_RASTREAR),

                WaitUntil.the(DetallePage.CODIGO, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}