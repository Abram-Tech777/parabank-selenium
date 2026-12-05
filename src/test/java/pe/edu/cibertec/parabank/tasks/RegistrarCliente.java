package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.APELLIDO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.BOTON_REGISTRAR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CIUDAD;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CLAVE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CODIGO_POSTAL;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CONFIRMACION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.DIRECCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ESTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.NOMBRE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.SSN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TELEFONO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.USUARIO;

public class RegistrarCliente {

    public static Performable conLosDatos(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro para " + cliente.usuario(),
                EscribirSiHayValor.en(NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(ESTADO, cliente.estado()),
                EscribirSiHayValor.en(CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(SSN, cliente.ssn()),
                EscribirSiHayValor.en(USUARIO, cliente.usuario()),
                EscribirSiHayValor.en(CLAVE, cliente.clave()),
                EscribirSiHayValor.en(CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR)
        );
    }

    private RegistrarCliente() {
    }
}
