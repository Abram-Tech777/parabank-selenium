package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;

import java.util.concurrent.ThreadLocalRandom;

public final class ClienteDePrueba {

    public static Cliente nuevo() {
        return new Cliente(
                "Ana",
                "Torres",
                "Av. Siempre 123",
                "Lima",
                "Lima",
                "15001",
                "999888777",
                String.valueOf(ThreadLocalRandom.current().nextInt(100_000_000, 1_000_000_000)),
                DatosDePrueba.usuarioAleatorio(),
                "Clave123",
                "Clave123"
        );
    }

    private ClienteDePrueba() {
    }
}
