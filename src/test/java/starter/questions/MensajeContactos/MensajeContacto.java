package starter.questions.MensajeContactos;

import net.serenitybdd.screenplay.Question;
import starter.ui.GestionContactosPage;

public class MensajeContacto {
    public static Question<String>TitleContact(){
        return actor -> GestionContactosPage.TITLE_ADD_CONTACT.resolveFor(actor).getText();
    }

    public static Question<String>MensajeErrorContacto(){
        return actor -> GestionContactosPage.Message_Error.resolveFor(actor).getText();
    }
}
