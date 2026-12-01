package com.helpy.app.logica;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Da formato a los datos que se muestran en pantalla. */
public final class Formatos {

    /** Español de Ecuador: la calificación se escribe con coma decimal (4,8). */
    public static final Locale ESPANOL = Locale.forLanguageTag("es-EC");

    private Formatos() {
    }

    /** "3 meses en Helpy", "1 año en Helpy", "2 años y 1 mes en Helpy". */
    public static String tiempoEnHelpy(int meses) {
        if (meses < 1) {
            return "Nuevo en Helpy";
        }
        int anios = meses / 12;
        int resto = meses % 12;
        StringBuilder texto = new StringBuilder();
        if (anios > 0) {
            texto.append(anios).append(anios == 1 ? " año" : " años");
        }
        if (resto > 0) {
            if (texto.length() > 0) {
                texto.append(" y ");
            }
            texto.append(resto).append(resto == 1 ? " mes" : " meses");
        }
        return texto.append(" en Helpy").toString();
    }

    /** Calificación con un decimal: 4,8. */
    public static String calificacion(double valor) {
        return String.format(ESPANOL, "%.1f", valor);
    }

    /** Precio en dólares: $12. */
    public static String precio(int dolares) {
        return "$" + dolares;
    }

    /** Hora de un mensaje: 14:05. */
    public static String hora(long milisegundos) {
        return new SimpleDateFormat("HH:mm", ESPANOL).format(new Date(milisegundos));
    }
}
