package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    // TODO Pregunta 1: agrega un @DataTableType que convierta la tabla del formulario en un Cliente.
}
