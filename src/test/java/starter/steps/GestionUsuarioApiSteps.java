package starter.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import lombok.var;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.hamcrest.core.IsNull.notNullValue;
import static org.hamcrest.core.StringContains.containsString;

public class GestionUsuarioApiSteps {

    private Response response;
    private String token;

    @Given("que el usuario está autenticado con un token válido")
    public void autenticarUsuario() {
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/users/login";

        response = given()
                .contentType("application/json")
                .body("{ \"email\": \"martina@test.com\", \"password\": \"Test123!\" }")
                .when()
                .post("/users/login");

        token = response.then().statusCode(200).extract().path("token");
    }

    @When("envio la solicitud POST a {string} con:")
    public void envioSolicitudPost(String endpoint, io.cucumber.datatable.DataTable dataTable) {
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/contacts";

        // Convertir tabla de datos a JSON
        var map = dataTable.asMaps().get(0);

        response = given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token) // Aquí se usa el token
                .body(map)
                .when()
                .post(endpoint);
    }

    @When("envio la solicitud GET a {string}")
    public void envioSolicitudGet(String endpoint) {
        response = given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .when()
                .get(endpoint);
    }

    @When("envio la solicitud GET a {string} con un id válido")
    public void envioSolicitudGetConIdValido(String endpoint) {
        response = given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .when()
                .get(endpoint, "CONTACT_ID_VALIDO"); // aquí reemplaza con un id real creado en tus tests
    }

    @When("envio la solicitud PUT a {string} con un id válido y:")
    public void envioSolicitudPutConIdValido(String endpoint, io.cucumber.datatable.DataTable dataTable) {
        // Convertir la tabla de datos en un Map
        var map = dataTable.asMaps().get(0);

        response = given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .body(map)
                .when()
                .put(endpoint, "CONTACT_ID_VALIDO"); // aquí reemplaza con un id real creado en tus tests
    }

    @When("envio la solicitud DELETE a {string} con:")
    public void envioSolicitudDeleteConId(String endpoint, DataTable dataTable) {
        String id = dataTable.asMaps().get(0).get("id");
        response = given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .when()
                .delete(endpoint, id);
    }

    @Then("la respuesta debe tener codigo {int}")
    public void validarCodigoRespuesta(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("el campo {string} debe ser {string}")
    public void validarCampoRespuesta(String campo, String valorEsperado) {
        response.then().body(campo, equalTo(valorEsperado));
    }

    @Then("el mensaje debe contener {string}")
    public void validarMensajeError(String mensajeEsperado) {
        response.then().body("message", containsString(mensajeEsperado));
    }

    @Then("la respuesta debe contener un token válido")
    public void validarToken() {
        response.then().body("token", notNullValue());
    }



}
