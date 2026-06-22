package starter.tasks.RegistroUsuario.BotonesRegistro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import starter.ui.GestionUsuarioPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SignUp implements Performable {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(GestionUsuarioPage.BUTTON_SIGN_UP),
                WaitUntil.the(GestionUsuarioPage.TITLE_ADD_USER,isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
