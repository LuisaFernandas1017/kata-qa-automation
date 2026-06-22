package starter.questions.MensajeLogin;

import net.serenitybdd.screenplay.Question;
import starter.ui.GestionUsuarioPage;

public class MensajeLogin {

    public static Question<String> ErrorLogin(){
        return actor -> GestionUsuarioPage.MESSAGE_ERROR_LOGIN.resolveFor(actor).getText();
    }
}
