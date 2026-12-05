package pe.edu.cibertec.parabank.models;

import static java.util.Objects.requireNonNullElse;

public record Pago(String nombre, String direccion, String ciudad, String estado,
                   String codigoPostal, String telefono, String cuenta,
                   String verificacion, String monto) {

    public Pago {
        nombre = requireNonNullElse(nombre, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        cuenta = requireNonNullElse(cuenta, "");
        verificacion = requireNonNullElse(verificacion, "");
        monto = requireNonNullElse(monto, "");
    }
}
