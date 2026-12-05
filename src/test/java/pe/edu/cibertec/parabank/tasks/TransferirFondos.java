package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsSelectOption;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.BOTON_TRANSFERIR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_DESTINO_TRANSFERENCIA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_ORIGEN_TRANSFERENCIA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.ENLACE_TRANSFERIR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.MONTO_TRANSFERENCIA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.RESULTADO_TRANSFERENCIA;

public class TransferirFondos {

    public static Performable deMonto(String monto, String cuentaOrigen, String cuentaDestino) {
        return Task.where("{0} transfiere " + monto + " de la cuenta " + cuentaOrigen
                        + " a la cuenta " + cuentaDestino,
                Click.on(ENLACE_TRANSFERIR),
                WaitUntil.the(MONTO_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                WaitUntil.the(CUENTA_ORIGEN_TRANSFERENCIA, containsSelectOption(cuentaOrigen))
                        .forNoMoreThan(Duration.ofSeconds(20)),
                WaitUntil.the(CUENTA_DESTINO_TRANSFERENCIA, containsSelectOption(cuentaDestino))
                        .forNoMoreThan(Duration.ofSeconds(20)),
                Enter.theValue(monto).into(MONTO_TRANSFERENCIA),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(CUENTA_ORIGEN_TRANSFERENCIA),
                SelectFromOptions.byVisibleText(cuentaDestino).from(CUENTA_DESTINO_TRANSFERENCIA),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(RESULTADO_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private TransferirFondos() {
    }
}
