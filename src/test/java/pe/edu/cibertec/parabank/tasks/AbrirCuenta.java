package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsSelectOption;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.BOTON_ABRIR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_ORIGEN_APERTURA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.ENLACE_ABRIR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.NUEVA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.TIPO_CUENTA;

public class AbrirCuenta {

    public static Performable deTipo(String tipo, String cuentaOrigen) {
        return Task.where("{0} abre una cuenta de tipo " + tipo + " desde la cuenta " + cuentaOrigen,
                Click.on(ENLACE_ABRIR_CUENTA),
                WaitUntil.the(TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                WaitUntil.the(CUENTA_ORIGEN_APERTURA, containsSelectOption(cuentaOrigen))
                        .forNoMoreThan(Duration.ofSeconds(20)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(CUENTA_ORIGEN_APERTURA),
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private AbrirCuenta() {
    }
}
