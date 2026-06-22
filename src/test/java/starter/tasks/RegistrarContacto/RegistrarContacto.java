package starter.tasks.RegistrarContacto;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.GestionContactosPage;

public class RegistrarContacto implements Task {

    private final String firstName;
    private final String lastName;
    private final String dateofBirth;
    private final String email;
    private final String phone;
    private final String streetAddress1;
    private final String streetAddress2;
    private final String city;
    private final String state;
    private final String postalCode;
    private final String country;

    public RegistrarContacto(String firstName,String lastName,String dateofBirth,String email,String phone,String streetAddress1,String streetAddress2,String city,String state,String postalCode,String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateofBirth = dateofBirth;
        this.email = email;
        this.phone = phone;
        this.streetAddress1 = streetAddress1;
        this.streetAddress2 = streetAddress2;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.country = country;
    }

    public static RegistrarContacto conDatos(String firstName,String lastName,String dateofBirth,String email,String phone,String streetAddress1,String streetAddress2,String city,String state,String postalCode,String country){
        return new RegistrarContacto(firstName,lastName,dateofBirth,email,phone,streetAddress1,streetAddress2,city,state,postalCode,country);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Enter.theValue(firstName).into(GestionContactosPage.FIRST_NAME),
                Enter.theValue(lastName).into(GestionContactosPage.LAST_NAME),
                Enter.theValue(dateofBirth).into(GestionContactosPage.DATE_OF_BIRTH),
                Enter.theValue(email).into(GestionContactosPage.EMAIL),
                Enter.theValue(phone).into(GestionContactosPage.PHONE),
                Enter.theValue(streetAddress1).into(GestionContactosPage.STREET_ADDRESS_1),
                Enter.theValue(streetAddress2).into(GestionContactosPage.STREET_ADDRESS_2),
                Enter.theValue(city).into(GestionContactosPage.CITY),
                Enter.theValue(state).into(GestionContactosPage.PROVINCE),
                Enter.theValue(postalCode).into(GestionContactosPage.POSTAL_CODE),
                Enter.theValue(country).into(GestionContactosPage.COUNTRY)
        );

    }
}
