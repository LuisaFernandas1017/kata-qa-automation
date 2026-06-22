package starter.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("https://thinking-tester-contact-list.herokuapp.com/")
public class GestionUsuarioPage extends PageObject {

    public static Target BUTTON_SIGN_UP = Target.the("Boton sign up")
            .located(By.xpath("//*[@id=\"signup\"]"));

    public static Target TITLE_ADD_USER = Target.the("Titulo de add user")
            .located(By.xpath("//h1[text()='Add User']"));

    public static Target FIRST_NAME = Target.the("First Name")
            .located(By.xpath("//*[@id=\"firstName\"]"));

    public static Target LAST_NAME = Target.the("Last Name")
            .located(By.xpath("//*[@id=\"lastName\"]"));

    public static Target EMAIL = Target.the("Email")
            .located(By.xpath("//*[@id=\"email\"]"));

    public static Target PASSWORD = Target.the("Password")
            .located(By.xpath("//*[@id=\"password\"]"));

    public static Target BUTTON_SUBMIT = Target.the("Boton submit")
            .located(By.xpath("//*[@id=\"submit\"]"));

    public static Target TITLE_CONTACT_LIST = Target.the("tittle contact list")
            .located(By.xpath("//h1[text()='Contact List']"));

    public static Target MESSAGE_ERROR_REGISTER_USER = Target.the("tittle contact list")
            .located(By.xpath("//*[@id='error' and contains(text(),'shorter than the minimum allowed length')]"));

    public static Target MESSAGE_ERROR_LOGIN = Target.the("Message error login")
            .located(By.xpath("//*[@id='error' and contains(text(),'Incorrect username or password')]"));
}
