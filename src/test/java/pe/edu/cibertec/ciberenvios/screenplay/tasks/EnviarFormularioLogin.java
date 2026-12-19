package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EnviarFormularioLogin implements Task {

    private final String usuario;
    private final String clave;

    public EnviarFormularioLogin(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static EnviarFormularioLogin usuarioVacio() {
        return instrumented(EnviarFormularioLogin.class, "", "Cibertec123");
    }

    public static EnviarFormularioLogin claveVacia() {
        return instrumented(EnviarFormularioLogin.class, "ana", "");
    }

    @Override
    @Step("{0} envía el formulario de login")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(LoginPage.USUARIO),
                Clear.field(LoginPage.CLAVE),
                Enter.theValue(usuario).into(LoginPage.USUARIO),
                Enter.theValue(clave).into(LoginPage.CLAVE),
                Click.on(LoginPage.BOTON_INGRESAR)
        );
    }
}