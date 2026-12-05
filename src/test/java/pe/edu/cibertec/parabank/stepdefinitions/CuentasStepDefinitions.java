package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElTextoDe;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.ClienteDePrueba;

import java.math.BigDecimal;
import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.ENLACE_RESUMEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.NUEVA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.PRIMERA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaComun.MENSAJE_RESULTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.RESULTADO_TRANSFERENCIA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.saldoDe;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TITULO_BIENVENIDA;

public class CuentasStepDefinitions {

    @Given("que Ana es un cliente registrado en ParaBank")
    public void anaEsUnClienteRegistrado() {
        Actor actor = OnStage.theActorCalled("Ana");
        Cliente cliente = ClienteDePrueba.nuevo();

        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(cliente),
                WaitUntil.the(TITULO_BIENVENIDA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());

        actor.attemptsTo(Click.on(ENLACE_RESUMEN));
        String cuentaPrincipal = ElTextoDe.en(PRIMERA_CUENTA).answeredBy(actor);
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipo) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(AbrirCuenta.deTipo(tipo, cuentaPrincipal));
        String nuevaCuenta = ElTextoDe.en(NUEVA_CUENTA).answeredBy(actor);
        actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTextoDe.en(MENSAJE_RESULTADO)).isEqualTo(mensaje)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(Click.on(ENLACE_RESUMEN));
        String saldoInicial = ElTextoDe.en(saldoDe(nuevaCuenta)).answeredBy(actor);
        actor.remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);

        actor.attemptsTo(TransferirFondos.deMonto(monto, cuentaPrincipal, nuevaCuenta));
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieronDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        String esperado = monto + " has been transferred from account #" + cuentaPrincipal
                + " to account #" + nuevaCuenta + ".";

        actor.attemptsTo(
                Ensure.that(ElTextoDe.en(RESULTADO_TRANSFERENCIA)).isEqualTo(esperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentarEn(String monto) {
        Actor actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        String saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);

        actor.attemptsTo(Click.on(ENLACE_RESUMEN));
        String saldoFinal = ElTextoDe.en(saldoDe(nuevaCuenta)).answeredBy(actor);

        BigDecimal aumento = dinero(saldoFinal).subtract(dinero(saldoInicial));
        actor.attemptsTo(
                Ensure.that(aumento.compareTo(dinero(monto)) == 0).isTrue()
        );
    }

    private static BigDecimal dinero(String valor) {
        return new BigDecimal(valor.replace("$", "").replace(",", "").trim());
    }
}
