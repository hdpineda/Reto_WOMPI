package com.wompi.stepdefinitions;

import com.wompi.questions.LaRespuesta;
import com.wompi.tasks.ObtenerTokenAceptacion;
import com.wompi.tasks.RealizarPagoNequi;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.model.util.EnvironmentVariables;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class TransaccionesStepDefinition {

    private EnvironmentVariables environmentVariables;

    @Before
    public void setTheStage() {
        String baseUrl = environmentVariables.optionalProperty("environments.default.base.url")
                .orElse("https://api-sandbox.co.uat.wompi.dev/v1");
                
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("Harold").whoCan(CallAnApi.at(baseUrl));
    }

    @Given("que el {string} obtiene el token de aceptacion de Wompi")
    public void obtenerToken(String actorName) {
        theActorInTheSpotlight().attemptsTo(
            ObtenerTokenAceptacion.deWompi()
        );
    }

    @When("solicita la creacion de una transaccion con los siguientes datos:")
    public void solicitaLaCreacionDeUnaTransaccion(List<Map<String, String>> datos) {
        theActorInTheSpotlight().attemptsTo(
                RealizarPagoNequi.conDatos(datos.get(0))
        );
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(Integer codigo) {
        theActorInTheSpotlight().should(
                seeThat("El codigo de estado", 
                LaRespuesta.elCodigoDeEstado(), org.hamcrest.Matchers.equalTo(codigo))
        );
    }

    @Then("el estado de la transaccion debe ser {string}")
    public void elEstadoDeLaTransaccionDebeSer(String estado) {
        theActorInTheSpotlight().should(
                seeThat("El estado de la transacción", 
                LaRespuesta.elValorDelCampo("data.status"), org.hamcrest.Matchers.equalTo(estado))
        );
    }

    
    @Then("la respuesta debe contener el ID de la transaccion")
    public void laRespuestaDebeContenerElIDDeLaTransaccion() {
        
        theActorInTheSpotlight().should(
                seeThat("El ID de la transacción",
                LaRespuesta.elValorDelCampo("data.id"), org.hamcrest.Matchers.notNullValue())
        );
    }

    @Then("el mensaje de error debe contener {string} en el campo {string}")
    public void elMensajeDeErrorDebeContener(String mensajeEsperado, String campoError) {
        theActorInTheSpotlight().should(
                seeThat("El mensaje de error", 
                LaRespuesta.elMensajeDeError(campoError), org.hamcrest.Matchers.containsString(mensajeEsperado))
        );
    }

    

    

}
