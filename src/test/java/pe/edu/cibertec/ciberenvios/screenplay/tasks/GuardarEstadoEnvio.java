package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GuardarEstadoEnvio implements Task {

    public static GuardarEstadoEnvio actual() {
        return instrumented(GuardarEstadoEnvio.class);
    }

    @Override
    @Step("{0} guarda el estado actual del envío")
    public <T extends Actor> void performAs(T actor) {

        String estado = DetalleEnvio.estado().answeredBy(actor);

        actor.remember("estadoInicialEnvio", estado);
    }
}