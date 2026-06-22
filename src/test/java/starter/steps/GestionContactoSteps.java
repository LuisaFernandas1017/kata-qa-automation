package starter.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import starter.questions.DetalleContacto.DetalleContacto;
import starter.questions.MensajeContactos.MensajeContacto;
import starter.tasks.BotonesRegistro.AddNewContact;
import starter.ui.GestionContactosPage;
import starter.ui.GestionUsuarioPage;


import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class GestionContactoSteps {


    @And("El usuario hace clic en el boton Add a New Contact$")
    public void bottonAddNewContact(){

        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(GestionContactosPage.BUTTON_ADD_NEW_CONTACT)
        );

    }


    @And("se visualiza el módulo Add Contact")
    public void seVisualizaElMóduloAddContact() {
        // Write code here that turns the phrase above into concrete actions
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeContacto.TitleContact(), equalTo("Add Contact"))
        );
    }

    @And("ingresamos los datos del contacto")
    public void ingresamosLosDatosDelContacto(DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        List<String> datos = dataTable.asList();
        OnStage.theActorInTheSpotlight().attemptsTo(
                Enter.theValue(datos.get(0)).into(GestionContactosPage.FIRST_NAME),
                Enter.theValue(datos.get(1)).into(GestionContactosPage.LAST_NAME),
                Enter.theValue(datos.get(2)).into(GestionContactosPage.DATE_OF_BIRTH),
                Enter.theValue(datos.get(3)).into(GestionContactosPage.EMAIL),
                Enter.theValue(datos.get(4)).into(GestionContactosPage.PHONE),
                Enter.theValue(datos.get(5)).into(GestionContactosPage.STREET_ADDRESS_1),
                Enter.theValue(datos.get(6)).into(GestionContactosPage.STREET_ADDRESS_2),
                Enter.theValue(datos.get(7)).into(GestionContactosPage.CITY),
                Enter.theValue(datos.get(8)).into(GestionContactosPage.PROVINCE),
                Enter.theValue(datos.get(9)).into(GestionContactosPage.POSTAL_CODE),
                Enter.theValue(datos.get(10)).into(GestionContactosPage.COUNTRY),
                Click.on(GestionContactosPage.BUTTON_SUBMIT)
        );

    }

    @Then("se visualizan los contactos anadidos en la lista")
    public void elContactoSeCreaYSeVisualizaEnLaLista(DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        List<Map<String, String>> contactos = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> datos : contactos) {
            OnStage.theActorInTheSpotlight().should(
                    seeThat(DetalleContacto.Nombre(), equalTo(datos.get("Name"))),
                    seeThat(DetalleContacto.Fecha(), equalTo(datos.get("Birthdate"))),
                    seeThat(DetalleContacto.Correo(), equalTo(datos.get("Email"))),
                    seeThat(DetalleContacto.Phone(), equalTo(datos.get("Phone"))),
                    seeThat(DetalleContacto.Direccion(), equalTo(datos.get("Address"))),
                    seeThat(DetalleContacto.Ciudad(), equalTo(datos.get("City"))),
                    seeThat(DetalleContacto.pais(), equalTo(datos.get("Country")))
            );
        }
    }

    @Then("debería visualizarse el mensaje de error")
    public void deberíaVisualizarseElMensajeDeError() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeContacto.MensajeErrorContacto(), containsString("Contact validation failed"))
        );
    }
}
