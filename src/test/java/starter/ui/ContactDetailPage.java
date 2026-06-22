package starter.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ContactDetailPage extends PageObject {

    public static final Target NOMBRE = Target.the("nombre del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[2]");

    public static final Target FECHA_NACIMIENTO = Target.the("fecha de nacimiento")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[3]");

    public static final Target EMAIL = Target.the("email del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[4]");

    public static final Target TELEFONO = Target.the("teléfono del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[5]");

    public static final Target DIRECCION = Target.the("dirección del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[6]");

    public static final Target CIUDAD = Target.the("ciudad del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[7]");


    public static final Target PAIS = Target.the("país del contacto")
            .locatedBy("//*[@id='myTable']/tr[last()]/td[8]");




}
