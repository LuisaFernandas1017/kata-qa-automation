package starter.tasks.RegistroUsuario;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.GestionUsuarioPage;

public class RegistrarUsuario implements Task {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;

    public RegistrarUsuario(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public static RegistrarUsuario conDatos(String firstName, String lastName, String email, String password) {
        return new RegistrarUsuario(firstName, lastName, email, password);
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(GestionUsuarioPage.FIRST_NAME),
                Enter.theValue(lastName).into(GestionUsuarioPage.LAST_NAME),
                Enter.theValue(email).into(GestionUsuarioPage.EMAIL),
                Enter.theValue(password).into(GestionUsuarioPage.PASSWORD)
        );
    }
}
