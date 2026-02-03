package com.wompi.tasks;

import com.wompi.utils.WompiEndpoints;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.thucydides.model.util.EnvironmentVariables;
import net.thucydides.model.environment.SystemEnvironmentVariables;

public class ObtenerTokenAceptacion {

    public static Performable deWompi() {
        return Task.where("{0} obtiene el token de aceptación",
            actor -> {
                EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();
                // Asegúrate de que esta KEY sea exactamente la que usaste en Postman (con Q normal)
                String publicKey = env.optionalProperty("wompi.public.key")
                        .orElse("pub_stagtest_g2u0HQd3ZMh05hsSgTS2lUV8t3s4mOt7");

                actor.attemptsTo(
                    Get.resource(WompiEndpoints.ACEPTACION_TERMINOS)
                        .with(request -> request
                            .pathParam("publicKey", publicKey)
                            .log().all()
                        )
                );

                // Diagnóstico visual
                String body = SerenityRest.lastResponse().asString();
                int statusCode = SerenityRest.lastResponse().statusCode();
                
                System.out.println("DEBUG - STATUS CODE: " + statusCode);
                System.out.println("DEBUG - BODY RECIBIDO: " + body);

                if (statusCode != 200) {
                    throw new RuntimeException("La API respondió con error " + statusCode + ". Revisa la URL y la Llave.");
                }

                String acceptanceToken = SerenityRest.lastResponse()
                        .jsonPath()
                        .getString("data.presigned_acceptance.acceptance_token");

                if (acceptanceToken == null) {
                    throw new RuntimeException("El JSON llegó pero el campo 'acceptance_token' es nulo. Revisa el GPath.");
                }

                actor.remember("acceptance_token", acceptanceToken);
            }
        );
    }
}
