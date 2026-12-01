package com.helpy.app.datos;

import com.helpy.app.logica.Texto;
import com.helpy.app.modelo.Trabajador;

/**
 * Respuestas automáticas del trabajador en el chat.
 * Helpy no tiene servidor: el trabajador "responde" según las palabras del mensaje.
 */
public final class ChatSimulado {

    private static final String[] RESPUESTAS_GENERALES = {
            "Entiendo. ¿Desde cuándo tienes ese problema?",
            "Listo, con eso ya me hago una idea. ¿Coordinamos la visita?",
            "De acuerdo. Te escribo por aquí cuando vaya en camino."
    };

    private ChatSimulado() {
    }

    /** Primer mensaje del trabajador al abrir el chat. */
    public static String saludo(Trabajador trabajador) {
        return "¡Hola! Soy " + trabajador.getPrimerNombre()
                + ". Gracias por contratarme. Cuéntame qué problema tienes y en qué sector vives.";
    }

    /**
     * Respuesta del trabajador a un mensaje del cliente.
     *
     * @param respuestasPrevias cuántas respuestas dio antes, para no repetir siempre la misma
     */
    public static String responder(String mensaje, Trabajador trabajador, int respuestasPrevias) {
        String[] palabras = Texto.palabras(mensaje);
        if (contiene(palabras, "precio", "cuanto", "cobra", "costo", "valor", "tarifa", "pago")) {
            return "Mi tarifa es de $" + trabajador.getPrecioPorHora()
                    + " por hora. Cuando vea el trabajo te confirmo cuántas horas tomará.";
        }
        if (contiene(palabras, "hoy", "manana", "cuando", "hora", "tarde", "noche", "dia", "disponible", "venir", "llega")) {
            return "Puedo ir hoy en la tarde o mañana desde las 08:00. ¿Qué horario te queda mejor?";
        }
        if (contiene(palabras, "direccion", "ubicacion", "donde", "sector", "barrio", "calle", "vivo")) {
            return "Perfecto. Envíame la dirección exacta y una referencia para llegar sin problema.";
        }
        if (contiene(palabras, "material", "repuesto", "herramienta")) {
            return "Llevo mis herramientas. Si hacen falta materiales o repuestos, te paso la lista y el costo antes de comprarlos.";
        }
        if (contiene(palabras, "gracias")) {
            return "¡Con gusto! Cualquier cosa me escribes por aquí.";
        }
        if (contiene(palabras, "hola", "buenas", "buenos")) {
            return "¡Hola! ¿En qué te puedo ayudar?";
        }
        return RESPUESTAS_GENERALES[Math.abs(respuestasPrevias) % RESPUESTAS_GENERALES.length];
    }

    /** true si alguna palabra del mensaje empieza con alguna de las claves ("horas" empieza con "hora"). */
    private static boolean contiene(String[] palabras, String... claves) {
        for (String palabra : palabras) {
            for (String clave : claves) {
                if (palabra.startsWith(clave)) {
                    return true;
                }
            }
        }
        return false;
    }
}
