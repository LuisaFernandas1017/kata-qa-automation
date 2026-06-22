package starter.questions.DetalleContacto;

import net.serenitybdd.screenplay.Question;
import starter.ui.ContactDetailPage;
import starter.ui.GestionContactosPage;

public class DetalleContacto {

    public static Question<String>Nombre(){
        return actor -> ContactDetailPage.NOMBRE.resolveFor(actor).getText();
    }

    public static Question<String>Fecha(){
        return actor -> ContactDetailPage.FECHA_NACIMIENTO.resolveFor(actor).getText();
    }

    public static Question<String>Correo(){
        return actor -> ContactDetailPage.EMAIL.resolveFor(actor).getText();
    }

    public static Question<String>Phone(){
        return actor -> ContactDetailPage.TELEFONO.resolveFor(actor).getText();
    }

    public static Question<String>Direccion(){
        return actor -> ContactDetailPage.DIRECCION.resolveFor(actor).getText();
    }

    public static Question<String>Ciudad(){
        return actor -> ContactDetailPage.CIUDAD.resolveFor(actor).getText();
    }

    public static Question<String>pais(){
        return actor -> ContactDetailPage.PAIS.resolveFor(actor).getText();
    }
}
