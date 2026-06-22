package starter.tasks.BotonesRegistro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import starter.ui.GestionContactosPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddNewContact implements Performable {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(GestionContactosPage.BUTTON_ADD_NEW_CONTACT),
                WaitUntil.the(GestionContactosPage.TITLE_ADD_CONTACT,isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
