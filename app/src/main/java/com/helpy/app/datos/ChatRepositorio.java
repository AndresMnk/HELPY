package com.helpy.app.datos;

import java.util.HashMap;
import java.util.Map;

/**
 * Guarda en memoria los chats abiertos mientras la app está en uso.
 * Si vuelves a contratar a la misma persona, ves la conversación anterior.
 * Al cerrar la app por completo, los chats se borran.
 */
public final class ChatRepositorio {

    private static final Map<String, Conversacion> CONVERSACIONES = new HashMap<>();

    private ChatRepositorio() {
    }

    public static synchronized Conversacion conversacionCon(String trabajadorId) {
        Conversacion conversacion = CONVERSACIONES.get(trabajadorId);
        if (conversacion == null) {
            conversacion = new Conversacion();
            CONVERSACIONES.put(trabajadorId, conversacion);
        }
        return conversacion;
    }
}
