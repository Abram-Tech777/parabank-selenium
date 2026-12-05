package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target NOMBRE = campo("customer.firstName");
    public static final Target APELLIDO = campo("customer.lastName");
    public static final Target DIRECCION = campo("customer.address.street");
    public static final Target CIUDAD = campo("customer.address.city");
    public static final Target ESTADO = campo("customer.address.state");
    public static final Target CODIGO_POSTAL = campo("customer.address.zipCode");
    public static final Target TELEFONO = campo("customer.phoneNumber");
    public static final Target SSN = campo("customer.ssn");
    public static final Target USUARIO = campo("customer.username");
    public static final Target CLAVE = campo("customer.password");
    public static final Target CONFIRMACION = campo("repeatedPassword");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//form[@id='customerForm']//input[@type='submit']");

    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida")
            .locatedBy("//div[@id='rightPanel']//h1[@class='title']");

    public static final Target MENSAJE_EXITO = Target.the("mensaje de registro exitoso")
            .locatedBy("//div[@id='rightPanel']//p[contains(normalize-space(),'Your account was created successfully')]");

    public static final Target ERROR_NOMBRE = error("customer.firstName.errors");
    public static final Target ERROR_SSN = error("customer.ssn.errors");
    public static final Target ERROR_CONFIRMACION = error("repeatedPassword.errors");

    public static Target errorDe(String campo) {
        return switch (campo) {
            case "nombre" -> ERROR_NOMBRE;
            case "ssn" -> ERROR_SSN;
            case "confirmacion" -> ERROR_CONFIRMACION;
            default -> throw new IllegalArgumentException("Campo sin error definido: " + campo);
        };
    }

    private static Target campo(String id) {
        return Target.the("campo " + id).locatedBy("//input[@id='" + id + "']");
    }

    private static Target error(String id) {
        return Target.the("error " + id).locatedBy("//span[@id='" + id + "']");
    }

    private PaginaRegistro() {
    }
}
