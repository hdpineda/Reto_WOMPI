package com.wompi.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class LaRespuesta {

    public static Question<Integer> elCodigoDeEstado() {
        return actor -> SerenityRest.lastResponse()
        .statusCode();
    }

    public static Question<String> elValorDelCampo(String jsonPath) {
        return actor -> SerenityRest.lastResponse()
        .jsonPath()
        .getString(jsonPath);
    }
    
    public static Question<String> elMensajeDeError(String campo) {
    return actor -> SerenityRest.lastResponse()
            .jsonPath()
            .getString("error.messages." + campo); 
    }
}
