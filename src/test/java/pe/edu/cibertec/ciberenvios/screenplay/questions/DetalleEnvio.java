package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class DetalleEnvio {

    public static Question<String> codigo() {
        return Text.of(DetallePage.CODIGO)
                .describedAs("código del envío");
    }

    public static Question<String> estado() {
        return Text.of(DetallePage.ESTADO)
                .describedAs("estado actual del envío");
    }

    public static Question<Boolean> mapaVisible() {
        return Visibility.of(DetallePage.MAPA)
                .describedAs("mapa de la ruta visible");
    }

    public static Question<String> errorAnulacion() {
        return Text.of(DetallePage.ERROR_ANULAR)
                .describedAs("mensaje de error de anulación");
    }
}