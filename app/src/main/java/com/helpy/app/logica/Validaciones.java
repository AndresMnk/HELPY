package com.helpy.app.logica;

import java.util.regex.Pattern;

/** Reglas para revisar los datos del formulario de registro. */
public final class Validaciones {

    private static final Pattern SOLO_LETRAS = Pattern.compile("[\\p{L}' .-]+");
    private static final Pattern CELULAR = Pattern.compile("09\\d{8}");
    private static final Pattern CORREO = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}");

    private Validaciones() {
    }

    /** Al menos un nombre y un apellido, solo con letras. */
    public static boolean nombresValidos(String nombres) {
        String limpio = limpiar(nombres);
        if (!SOLO_LETRAS.matcher(limpio).matches()) {
            return false;
        }
        return limpio.split(" ").length >= 2 && limpio.replace(" ", "").length() >= 4;
    }

    /**
     * Cédula ecuatoriana: 10 dígitos, provincia de 01 a 24 (o 30), tercer dígito menor que 6
     * y dígito verificador correcto según el algoritmo del módulo 10.
     */
    public static boolean cedulaValida(String cedula) {
        String numero = limpiar(cedula);
        if (!numero.matches("\\d{10}")) {
            return false;
        }
        int provincia = Integer.parseInt(numero.substring(0, 2));
        if ((provincia < 1 || provincia > 24) && provincia != 30) {
            return false;
        }
        if (numero.charAt(2) - '0' >= 6) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int digito = numero.charAt(i) - '0';
            int producto = (i % 2 == 0) ? digito * 2 : digito;   // coeficientes 2,1,2,1,...
            if (producto > 9) {
                producto -= 9;
            }
            suma += producto;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == numero.charAt(9) - '0';
    }

    /** Celular de Ecuador: 10 dígitos que empiezan con 09. Acepta espacios o guiones. */
    public static boolean celularValido(String celular) {
        String numero = limpiar(celular).replaceAll("[ -]", "");
        return CELULAR.matcher(numero).matches();
    }

    public static boolean correoValido(String correo) {
        return CORREO.matcher(limpiar(correo)).matches();
    }

    /** La ubicación solo necesita tener algo escrito, por ejemplo "Quito, La Carolina". */
    public static boolean ubicacionValida(String ubicacion) {
        return limpiar(ubicacion).length() >= 3;
    }

    private static String limpiar(String texto) {
        return texto == null ? "" : texto.trim().replaceAll("\\s+", " ");
    }
}
