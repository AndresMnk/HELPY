package com.helpy.app.logica;

import com.helpy.app.modelo.Oficio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Busca oficios por su nombre o por el problema que escribe el cliente.
 * Ejemplo: "fuga de agua" encuentra Fontanería y "se fue la luz" encuentra Electricidad.
 */
public final class Buscador {

    /** Palabras que no ayudan a distinguir un oficio de otro y se ignoran. */
    private static final Set<String> PALABRAS_VACIAS = new HashSet<>(Arrays.asList(
            "a", "al", "algo", "ayuda", "casa", "con", "de", "del", "el", "en", "es", "esta", "este",
            "fue", "hay", "hogar", "la", "las", "lo", "los", "me", "mi", "mis", "muy", "necesito",
            "no", "o", "para", "por", "problema", "que", "se", "su", "sus", "tengo", "un", "una",
            "uno", "y", "ya"));

    private Buscador() {
    }

    /**
     * Devuelve los oficios que coinciden con la búsqueda, primero los que coinciden con más palabras.
     * Si la búsqueda está vacía, devuelve todos los oficios en su orden original.
     */
    public static List<Oficio> buscar(List<Oficio> oficios, String consulta) {
        List<String> palabras = palabrasUtiles(consulta);
        if (palabras.isEmpty()) {
            return new ArrayList<>(oficios);
        }
        List<Oficio> resultado = new ArrayList<>();
        final Map<Oficio, Integer> puntos = new HashMap<>();
        for (Oficio oficio : oficios) {
            int coincidencias = contarCoincidencias(oficio, palabras);
            if (coincidencias > 0) {
                resultado.add(oficio);
                puntos.put(oficio, coincidencias);
            }
        }
        // Collections.sort mantiene el orden original cuando hay empate.
        Collections.sort(resultado, (a, b) -> Integer.compare(puntos.get(b), puntos.get(a)));
        return resultado;
    }

    /** Las palabras de la búsqueda sin tildes y sin palabras vacías. */
    static List<String> palabrasUtiles(String consulta) {
        List<String> utiles = new ArrayList<>();
        for (String palabra : Texto.palabras(consulta)) {
            if (!palabra.isEmpty() && !PALABRAS_VACIAS.contains(palabra)) {
                utiles.add(palabra);
            }
        }
        return utiles;
    }

    /** Cuántas palabras de la búsqueda aparecen en el nombre, la descripción o las palabras clave del oficio. */
    static int contarCoincidencias(Oficio oficio, List<String> palabras) {
        List<String> terminos = terminosDe(oficio);
        int total = 0;
        for (String palabra : palabras) {
            for (String termino : terminos) {
                if (coincide(termino, palabra)) {
                    total++;
                    break;
                }
            }
        }
        return total;
    }

    /**
     * Una palabra coincide con un término si es su comienzo ("tub" con "tuberia")
     * o si es el término con alguna letra más al final ("tuberias" con "tuberia").
     */
    static boolean coincide(String termino, String palabra) {
        if (termino.startsWith(palabra)) {
            return true;
        }
        return termino.length() >= 4 && palabra.startsWith(termino);
    }

    private static List<String> terminosDe(Oficio oficio) {
        List<String> terminos = new ArrayList<>();
        Collections.addAll(terminos, Texto.palabras(oficio.getNombre()));
        Collections.addAll(terminos, Texto.palabras(oficio.getDescripcion()));
        for (String clave : oficio.getPalabrasClave()) {
            Collections.addAll(terminos, Texto.palabras(clave));
        }
        terminos.removeAll(PALABRAS_VACIAS);
        return terminos;
    }
}
