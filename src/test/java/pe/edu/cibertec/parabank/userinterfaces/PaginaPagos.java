package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {

    public static final Target ENLACE_PAGO_SERVICIOS = Target.the("enlace Bill Pay")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Bill Pay']");

    public static final Target NOMBRE_BENEFICIARIO = Target.the("nombre del beneficiario")
            .locatedBy("//input[@name='payee.name']");

    public static final Target DIRECCION_BENEFICIARIO = Target.the("dirección del beneficiario")
            .locatedBy("//input[@name='payee.address.street']");

    public static final Target CIUDAD_BENEFICIARIO = Target.the("ciudad del beneficiario")
            .locatedBy("//input[@name='payee.address.city']");

    public static final Target ESTADO_BENEFICIARIO = Target.the("estado del beneficiario")
            .locatedBy("//input[@name='payee.address.state']");

    public static final Target CODIGO_POSTAL_BENEFICIARIO = Target.the("código postal del beneficiario")
            .locatedBy("//input[@name='payee.address.zipCode']");

    public static final Target TELEFONO_BENEFICIARIO = Target.the("teléfono del beneficiario")
            .locatedBy("//input[@name='payee.phoneNumber']");

    public static final Target CUENTA_BENEFICIARIO = Target.the("cuenta del beneficiario")
            .locatedBy("//input[@name='payee.accountNumber']");

    public static final Target VERIFICACION_CUENTA = Target.the("verificación de la cuenta del beneficiario")
            .locatedBy("//input[@name='verifyAccount']");

    public static final Target MONTO = Target.the("monto del pago")
            .locatedBy("//input[@name='amount']");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta origen del pago")
            .locatedBy("//select[@name='fromAccountId']");

    public static final Target BOTON_PAGAR = Target.the("botón Send Payment")
            .locatedBy("//input[@type='button' and @value='Send Payment']");

    public static final Target DETALLE_PAGO = Target.the("detalle del pago")
            .locatedBy("//div[@id='billpayResult']/p[span[@id='payeeName']]");

    public static final Target ERROR_VERIFICACION = Target.the("error de verificación de cuenta")
            .locatedBy("#validationModel-verifyAccount-mismatch");

    private PaginaPagos() {
    }
}
