package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.ConfirmarAnulacion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.GuardarEstadoEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioPorCodigo;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnulacionStepDefinitions {

    private Actor actor() {
        return OnStage.theActorInTheSpotlight();
    }

    @When("rastrea el envío {string}")
    public void rastreaEnvioPorCodigo(String codigo) {
        actor().attemptsTo(
                RastrearEnvioPorCodigo.conCodigo(codigo)
        );
    }

    @When("guarda el estado actual del envío")
    public void guardaEstadoActual() {
        actor().attemptsTo(
                GuardarEstadoEnvio.actual()
        );
    }

    @Then("el estado inicial debería ser {string}")
    public void verificaEstadoInicial(String estado) {
        actor().attemptsTo(
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estado)
        );
    }

    @When("intenta anular el envío")
    public void intentaAnularEnvio() {
        actor().attemptsTo(
                AnularEnvio.desdeElDetalle()
        );
    }

    @When("confirma la anulación")
    public void confirmaAnulacion() {
        actor().attemptsTo(
                ConfirmarAnulacion.aceptar()
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void verificaMensajeAnulacion(String mensaje) {
        actor().attemptsTo(
                WaitUntil.the(DetallePage.ERROR_ANULAR, isVisible())
                        .forNoMoreThan(10).seconds(),

                Ensure.that(DetalleEnvio.errorAnulacion())
                        .isEqualTo(mensaje)
        );
    }

    @Then("el estado del envío debería mantenerse igual")
    public void verificaEstadoSinCambios() {
        String estadoInicial = actor().recall("estadoInicialEnvio");

        actor().attemptsTo(
                Ensure.that(DetalleEnvio.estado())
                        .isEqualTo(estadoInicial)
        );
    }
}