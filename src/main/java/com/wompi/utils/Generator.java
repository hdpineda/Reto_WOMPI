package com.wompi.utils;

import com.google.common.hash.Hashing;
import java.nio.charset.StandardCharsets;

public class Generator {
    public static String firmaWompi(String ref, String monto, String moneda, String secret) {
        String cadena = ref + monto + moneda + secret;
        return Hashing.sha256()
                .hashString(cadena, StandardCharsets.UTF_8)
                .toString();
    }
}
