package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ValidacionesLogin;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.EnviarFormularioLogin;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {

    @When("inicia sesión con el usuario {string} y la clave {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @When("envía el formulario con el usuario vacío")
    public void enviaFormularioUsuarioVacio() {
        theActorInTheSpotlight().attemptsTo(
                EnviarFormularioLogin.usuarioVacio()
        );
    }

    @When("envía el formulario con la contraseña vacía")
    public void enviaFormularioClaveVacia() {
        theActorInTheSpotlight().attemptsTo(
                EnviarFormularioLogin.claveVacia()
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ValidacionesLogin.bienvenida()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el error de usuario {string}")
    public void deberiaVerErrorUsuario(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ValidacionesLogin.errorUsuario()).isEqualTo(mensaje)
        );
    }

    @Then("debería ver el error de contraseña {string}")
    public void deberiaVerErrorClave(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ValidacionesLogin.errorClave()).isEqualTo(mensaje)
        );
    }

    @Then("debería ver el error de credenciales {string}")
    public void deberiaVerErrorCredenciales(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ValidacionesLogin.errorCredenciales()).isEqualTo(mensaje)
        );
    }

    @Given("que Ana ingresó a CiberEnvíos")
    public void anaIngresoACiberEnvios() {

        theActorCalled("Ana").attemptsTo(
                AbrirCiberEnvios.enElLogin(),

                IniciarSesion.conCredenciales("ana", "Cibertec123"),

                WaitUntil.the(LoginPage.BIENVENIDA, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(ValidacionesLogin.bienvenida())
                        .isEqualTo("Hola, Ana Flores")
        );
    }
}