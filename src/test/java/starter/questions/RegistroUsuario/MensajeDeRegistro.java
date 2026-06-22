package starter.questions.RegistroUsuario;

import net.serenitybdd.screenplay.Question;
import starter.ui.GestionUsuarioPage;


public class MensajeDeRegistro {
    public static Question<String> UserRegistrer () {
        return actor -> GestionUsuarioPage.TITLE_CONTACT_LIST.resolveFor(actor).getText();
    }

    public static Question<String> ErrorRegister () {
        return actor -> GestionUsuarioPage.MESSAGE_ERROR_REGISTER_USER.resolveFor(actor).getText();
    }
}
