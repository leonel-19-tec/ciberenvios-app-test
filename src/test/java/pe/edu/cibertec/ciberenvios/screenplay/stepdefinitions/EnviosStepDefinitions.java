package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.GuardarCodigoEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarDestinatario;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarPaquete;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarPago;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraEnvio(DataTable tabla) {

        Map<String, String> datos = tabla.asMap(String.class, String.class);

        theActorInTheSpotlight().attemptsTo(
                RegistrarPaquete.conDatos(
                        datos.get("destino"),
                        datos.get("peso"),
                        datos.get("servicio")
                ),

                RegistrarDestinatario.conDatos(
                        datos.get("destinatario"),
                        datos.get("dni"),
                        datos.get("celular"),
                        datos.get("direccion")
                ),

                RegistrarPago.conCupon(datos.get("cupon"))
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirConstancia(String monto) {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaEnvio() {

        theActorInTheSpotlight().attemptsTo(
                GuardarCodigoEnvio.yVolverAlInicio(),
                RastrearEnvio.conCodigoRecibido()
        );
    }

    @Then("el envío debería estar {string}")
    public void verificaEstado(String estado) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void verificaCodigo() {

        String codigo = theActorInTheSpotlight().recall("codigoEnvio");

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void verificaMapa() {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.mapaVisible()).isEqualTo(true)
        );
    }
}