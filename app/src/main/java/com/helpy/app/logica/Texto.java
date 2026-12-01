package com.helpy.app.logica;

import java.text.Normalizer;
import java.util.Locale;

/** Utilidades para comparar textos sin importar tildes ni mayúsculas. */
public final class Texto {

    private Texto() {
    }

    /**
     * Pasa el texto a minúsculas y le quita las tildes:
     * "Fontanería" queda "fontaneria" y "Albañil" queda "albanil".
     */
    public static String normalizar(String texto) {
        if (texto == null) {
            return "";
        }
        String sinTildes = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return sinTildes.toLowerCase(Locale.ROOT).trim();
    }

    /** Separa un texto normalizado en palabras: "Fuga de agua" da [fuga, de, agua]. */
    public static String[] palabras(String texto) {
        String normal = normalizar(texto);
        if (normal.isEmpty()) {
            return new String[0];
        }
        return normal.split("[^a-z0-9]+");
    }
}
