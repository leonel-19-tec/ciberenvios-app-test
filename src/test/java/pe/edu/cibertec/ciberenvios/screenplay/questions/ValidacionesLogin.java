package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class ValidacionesLogin {

    public static Question<String> errorUsuario() {
        return Text.of(LoginPage.ERROR_USUARIO)
                .describedAs("mensaje de usuario obligatorio");
    }

    public static Question<String> errorClave() {
        return Text.of(LoginPage.ERROR_CLAVE)
                .describedAs("mensaje de contraseña obligatoria");
    }

    public static Question<String> errorCredenciales() {
        return Text.of(LoginPage.ERROR_LOGIN)
                .describedAs("mensaje de credenciales inválidas");
    }

    public static Question<String> bienvenida() {
        return Text.of(LoginPage.BIENVENIDA)
                .describedAs("saludo de bienvenida");
    }
}