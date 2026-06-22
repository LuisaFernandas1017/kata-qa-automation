package starter.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class GestionContactosPage extends PageObject {

    public static Target BUTTON_ADD_NEW_CONTACT = Target.the("button add new contact")
            .located(By.xpath("//*[@id=\"add-contact\"]"));

    public static Target TITLE_ADD_CONTACT = Target.the("Title de add contact")
            .located(By.xpath("//h1[text()='Add Contact']"));

    public static Target FIRST_NAME = Target.the("First name")
            .located(By.xpath("//*[@id=\"firstName\"]"));

    public static Target LAST_NAME = Target.the("Last name")
            .located(By.xpath("//*[@id=\"lastName\"]"));

    public static Target DATE_OF_BIRTH = Target.the("Date of birth")
            .located(By.xpath("//*[@id=\"birthdate\"]"));

    public static Target EMAIL = Target.the("Email")
            .located(By.xpath("//*[@id=\"email\"]"));

    public static Target PHONE = Target.the("Phone")
            .located(By.xpath("//*[@id=\"phone\"]"));

    public static Target STREET_ADDRESS_1 = Target.the("Street address 1")
            .located(By.xpath("//*[@id=\"street1\"]"));

    public static Target STREET_ADDRESS_2 = Target.the("Street address 2")
            .located(By.xpath("//*[@id=\"street2\"]"));

    public static Target CITY = Target.the("City")
            .located(By.xpath("//*[@id=\"city\"]"));

    public static Target PROVINCE = Target.the("Province")
            .located(By.xpath("//*[@id=\"stateProvince\"]"));

    public static Target POSTAL_CODE = Target.the("Postal code")
            .located(By.xpath("//*[@id=\"postalCode\"]"));

    public static Target COUNTRY = Target.the("Country")
            .located(By.xpath("//*[@id=\"country\"]"));

    public static Target BUTTON_SUBMIT = Target.the("Boton submit")
            .located(By.xpath("//*[@id=\"submit\"]"));

    public static Target Message_Error = Target.the("Message Error")
            .located(By.xpath("//*[@id='error' and contains(text(),'Contact validation failed')]"));




}
