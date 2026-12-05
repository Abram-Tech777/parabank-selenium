package pe.edu.cibertec.parabank.utils;

import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    public static String usuarioAleatorio() {
        return "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
    }

    private DatosDePrueba() {
    }
}
