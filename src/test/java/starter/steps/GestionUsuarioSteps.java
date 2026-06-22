package starter.steps;


import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import starter.questions.MensajeLogin.MensajeLogin;
import starter.questions.RegistroUsuario.MensajeDeRegistro;
import starter.tasks.Login.IniciarSesion;
import starter.tasks.RegistroUsuario.RegistrarUsuario;
import starter.tasks.RegistroUsuario.BotonesRegistro.SignUp;
import starter.ui.GestionUsuarioPage;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;


public class GestionUsuarioSteps {

    @Given("que Usuario abre la aplicacion Contact List")
    public void abrirAplicacion() {
        // Write code here that turns the phrase above into concrete actions
        OnStage.theActorInTheSpotlight().wasAbleTo(
                Open.browserOn().the(GestionUsuarioPage.class)
        );
    }

    @When("Doy clic en boton Sign up")
    public void doyClicEnBotonSignUp() {
        // Write code here that turns the phrase above into concrete actions
        theActorInTheSpotlight().attemptsTo(
            new SignUp()
        );
    }

    @Then("ingresamos los datos del usuario")
    public void ingresamosLosDatosDelUsuario(DataTable dataTable) {
        List<String> datos = dataTable.asList();
        String Primer_nombre = datos.get(0);
        String Segundo_nombre = datos.get(1);
        String email = datos.get(2);
        String password = datos.get(3);

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarUsuario.conDatos(Primer_nombre, Segundo_nombre, email, password)
        );

    }

    @And("Se visualiza el modulo Contact List")
    public void seVisualizaElMensajeEmailAddressIsAlreadyInUse() {
        // Write code here that turns the phrase above into concrete actions
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(GestionUsuarioPage.BUTTON_SUBMIT)
        );

        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(GestionUsuarioPage.TITLE_CONTACT_LIST, isVisible())
                        .forNoMoreThan(60).seconds()
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeDeRegistro.UserRegistrer(), equalTo("Contact List"))
        );

    }

    @And("Se visualiza el mensaje de error por registro incorrecto")
    public void seVisualizaElMensajeDeError() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(GestionUsuarioPage.BUTTON_SUBMIT)
        );
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeDeRegistro.ErrorRegister(), containsString("shorter than the minimum allowed length"))
        );
    }

    @When("Ingresamos usuario y contrasena")
    public void ingresamosUsuarioYContrasena(DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        List<String> datos = dataTable.asList();
        String email = datos.get(0);
        String password = datos.get(1);
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conDatos(email, password)
        );
    }

    @And("se visualiza el mensaje de error por acceso incorrecto")
    public void seVisualizaElMensajeDeErrorPorAccesoIncorrecto() {
        // Write code here that turns the phrase above into concrete actions
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(GestionUsuarioPage.BUTTON_SUBMIT)
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeLogin.ErrorLogin(), containsString("Incorrect username or password"))
        );
    }
}
