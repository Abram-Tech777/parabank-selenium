package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Pago;
import pe.edu.cibertec.parabank.questions.ElTextoDe;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.DETALLE_PAGO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ERROR_VERIFICACION;

public class PagosStepDefinitions {

    @When("paga el siguiente servicio:")
    public void pagaElSiguienteServicio(@Transpose Pago pago) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(PagarServicio.con(pago, cuentaPrincipal));
    }

    @Then("debería ver el detalle del pago a {string} por el monto {string} desde su cuenta principal")
    public void deberiaVerElDetalleDelPago(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String montoFormateado = "$" + new BigDecimal(monto)
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString();

        String esperado = "Bill Payment to " + beneficiario + " in the amount of " + montoFormateado
                + " from account " + cuentaPrincipal + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElTextoDe.en(DETALLE_PAGO)).isEqualTo(esperado)
        );
    }

    @Then("debería ver el error {string}")
    public void deberiaVerElError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTextoDe.en(ERROR_VERIFICACION)).isEqualTo(mensaje)
        );
    }
}
