package starter.tasks.BotonesRegistro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import starter.ui.GestionUsuarioPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Submit implements Performable {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(GestionUsuarioPage.BUTTON_SUBMIT),
                WaitUntil.the(GestionUsuarioPage.TITLE_CONTACT_LIST,isVisible()).forNoMoreThan(60).seconds()
        );
    }
}
