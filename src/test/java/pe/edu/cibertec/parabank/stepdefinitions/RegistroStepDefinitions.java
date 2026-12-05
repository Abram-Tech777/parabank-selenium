package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElTextoDe;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_EXITO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TITULO_BIENVENIDA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.errorDe;

public class RegistroStepDefinitions {

    @When("se registra con los siguientes datos:")
    public void seRegistraConLosSiguientesDatos(@Transpose Cliente cliente) {
        Actor actor = theActorInTheSpotlight();
        Cliente clienteConUsuario = cliente.usuario().isBlank()
                ? conUsuarioAleatorio(cliente)
                : cliente;

        System.out.println("Usuario generado: " + clienteConUsuario.usuario());
        actor.remember(ClavesMemoria.USUARIO, clienteConUsuario.usuario());
        actor.attemptsTo(RegistrarCliente.conLosDatos(clienteConUsuario));
    }

    @Then("debería ver el título de bienvenida con su usuario")
    public void deberiaVerElTituloDeBienvenidaConSuUsuario() {
        Actor actor = theActorInTheSpotlight();
        String usuario = actor.recall(ClavesMemoria.USUARIO);

        actor.attemptsTo(
                Ensure.that(ElTextoDe.en(TITULO_BIENVENIDA)).isEqualTo("Welcome " + usuario)
        );
    }

    @Then("debería ver el mensaje de registro {string}")
    public void deberiaVerElMensajeDeRegistro(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTextoDe.en(MENSAJE_EXITO)).isEqualTo(mensaje)
        );
    }

    @Then("debería ver el error {string} en el campo {string}")
    public void deberiaVerElErrorEnElCampo(String mensaje, String campo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTextoDe.en(errorDe(campo))).isEqualTo(mensaje)
        );
    }

    private static Cliente conUsuarioAleatorio(Cliente cliente) {
        return new Cliente(
                cliente.nombre(),
                cliente.apellido(),
                cliente.direccion(),
                cliente.ciudad(),
                cliente.estado(),
                cliente.codigoPostal(),
                cliente.telefono(),
                cliente.ssn(),
                DatosDePrueba.usuarioAleatorio(),
                cliente.clave(),
                cliente.confirmacion()
        );
    }
}
