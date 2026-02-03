package com.wompi.tasks;

import com.wompi.models.TransaccionNequiModel;
import com.wompi.utils.WompiEndpoints;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import com.wompi.utils.Generator;

import java.util.Map;

public class RealizarPagoNequi {

    public static Performable conDatos(Map<String, String> datos) {
        return Task.where("{0} intenta realizar un pago por Nequi",
            actor -> {
                String acceptanceToken = actor.recall("acceptance_token");
                
                // Configuración de llaves
                EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();
                String privateKey = env.optionalProperty("wompi.private.key")
                        .orElse("prv_stagtest_5i0ZGIGiFcDǪifYsXxvsny7Y37tKqFWg");
                String integridad = "stagtest_integrity_nAIBuqayW70XpUqJS4qf4STYiISd89Fp";
                String firma = Generator.firmaWompi(datos.get("reference"), datos.get("amountInCents"), datos.get("currency"), integridad);

                // Construcción del objeto de negocio
                TransaccionNequiModel body = TransaccionNequiModel.builder()
                        .acceptance_token(acceptanceToken)
                        .amount_in_cents(Long.parseLong(datos.get("amountInCents")))
                        .currency(datos.get("currency"))
                        .customer_email(datos.get("email"))
                        .reference(datos.get("reference"))
                        .signature(firma)
                        .payment_method(TransaccionNequiModel.PaymentMethod.builder()
                                .type("NEQUI")
                                .phone_number(datos.get("phoneNumber"))
                                .build())
                        .build();

                actor.attemptsTo(
                    Post.to(WompiEndpoints.CREAR_TRANSACCION)
                        .with(request -> request
                                .header("Authorization", "Bearer " + privateKey)
                                .body(body)
                                .log().all()
                        )
                );
                String bodyResponse = SerenityRest.lastResponse().asString();
                int statusCode = SerenityRest.lastResponse().statusCode();
                
                System.out.println("DEBUG - STATUS CODE: " + statusCode);
                System.out.println("DEBUG - BODY RECIBIDO: " + bodyResponse);
            }
        );
    }
}
