package starter.tasks.Login;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.GestionUsuarioPage;

public class IniciarSesion implements Task {

    private final String email;
    private final String password;

    public IniciarSesion(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public static IniciarSesion conDatos(String email, String password) {
        return new IniciarSesion(email, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(email).into(GestionUsuarioPage.EMAIL),
                Enter.theValue(password).into(GestionUsuarioPage.PASSWORD)
        );


    }
}
