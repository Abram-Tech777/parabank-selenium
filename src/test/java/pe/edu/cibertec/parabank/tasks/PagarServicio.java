package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Pago;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsSelectOption;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.BOTON_PAGAR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CIUDAD_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CODIGO_POSTAL_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CUENTA_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.DIRECCION_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ENLACE_PAGO_SERVICIOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ESTADO_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MONTO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.NOMBRE_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.TELEFONO_BENEFICIARIO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.VERIFICACION_CUENTA;

public class PagarServicio {

    public static Performable con(Pago pago, String cuentaOrigen) {
        return Task.where("{0} paga a " + pago.nombre() + " el monto " + pago.monto()
                        + " desde la cuenta " + cuentaOrigen,
                Click.on(ENLACE_PAGO_SERVICIOS),
                WaitUntil.the(NOMBRE_BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                WaitUntil.the(CUENTA_ORIGEN, containsSelectOption(cuentaOrigen))
                        .forNoMoreThan(Duration.ofSeconds(20)),
                Enter.theValue(pago.nombre()).into(NOMBRE_BENEFICIARIO),
                Enter.theValue(pago.direccion()).into(DIRECCION_BENEFICIARIO),
                Enter.theValue(pago.ciudad()).into(CIUDAD_BENEFICIARIO),
                Enter.theValue(pago.estado()).into(ESTADO_BENEFICIARIO),
                Enter.theValue(pago.codigoPostal()).into(CODIGO_POSTAL_BENEFICIARIO),
                Enter.theValue(pago.telefono()).into(TELEFONO_BENEFICIARIO),
                Enter.theValue(pago.cuenta()).into(CUENTA_BENEFICIARIO),
                Enter.theValue(pago.verificacion()).into(VERIFICACION_CUENTA),
                Enter.theValue(pago.monto()).into(MONTO),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(CUENTA_ORIGEN),
                Click.on(BOTON_PAGAR)
        );
    }

    private PagarServicio() {
    }
}
