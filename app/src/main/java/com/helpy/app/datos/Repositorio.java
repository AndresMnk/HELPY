package com.helpy.app.datos;

import com.helpy.app.modelo.Oficio;
import com.helpy.app.modelo.Trabajador;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Datos de ejemplo de Helpy: los oficios y los trabajadores que aparecen en la app.
 * Las personas son inventadas. Para agregar un oficio o un trabajador, añade una línea en estas listas.
 */
public final class Repositorio {

    private static final List<Oficio> OFICIOS = Collections.unmodifiableList(Arrays.asList(
            new Oficio("albanileria", "Albañilería", "🏗️",
                    "Paredes, pisos, grietas, humedad y pequeñas obras.",
                    "albañil", "pared", "muro", "grieta", "fisura", "piso", "cerámica", "baldosa",
                    "porcelanato", "humedad", "filtración", "techo", "gotera", "enlucido", "cemento",
                    "construcción", "ampliación", "obra"),
            new Oficio("carpinteria", "Carpintería", "🔨",
                    "Puertas, muebles, clósets, cajones y piezas de madera.",
                    "carpintero", "madera", "puerta", "mueble", "clóset", "armario", "cajón", "bisagra",
                    "mesa", "silla", "repisa", "cama", "barniz", "lacado"),
            new Oficio("fontaneria", "Fontanería", "🚰",
                    "Fugas de agua, tuberías, grifería, inodoros y desagües.",
                    "fontanero", "plomero", "plomería", "fuga", "agua", "tubería", "tubo", "grifo",
                    "llave de agua", "lavabo", "lavamanos", "lavaplatos", "inodoro", "baño", "ducha",
                    "desagüe", "tapado", "atascado", "cisterna", "goteo", "calefón"),
            new Oficio("electricidad", "Electricidad", "💡",
                    "Cortocircuitos, tomacorrientes, iluminación y tableros eléctricos.",
                    "electricista", "eléctrico", "luz", "corto", "cortocircuito", "enchufe",
                    "tomacorriente", "interruptor", "breaker", "foco", "lámpara", "cable", "cableado",
                    "apagón", "medidor", "chispa", "corriente"),
            new Oficio("soldadura", "Soldadura", "🔥",
                    "Rejas, puertas metálicas, portones y estructuras de metal.",
                    "soldador", "soldar", "metal", "metálica", "hierro", "acero", "reja", "portón",
                    "puerta metálica", "estructura", "pasamanos", "barandal", "oxidado"),
            new Oficio("pintura", "Pintura", "🎨",
                    "Paredes interiores y exteriores, fachadas y acabados.",
                    "pintor", "pintar", "pared", "fachada", "mancha", "empaste", "color", "techo",
                    "lacado"),
            new Oficio("cerrajeria", "Cerrajería", "🔑",
                    "Cerraduras, chapas, copias de llaves y aperturas de puertas.",
                    "cerrajero", "cerradura", "chapa", "llave", "candado", "trabada", "puerta",
                    "apertura", "copia"),
            new Oficio("electrodomesticos", "Electrodomésticos", "🔌",
                    "Refrigeradoras, lavadoras, cocinas y microondas.",
                    "técnico", "refrigeradora", "nevera", "lavadora", "secadora", "cocina", "horno",
                    "microondas", "licuadora", "electrodoméstico", "prende", "enciende"),
            new Oficio("jardineria", "Jardinería", "🌱",
                    "Césped, poda, plantas y mantenimiento de jardines.",
                    "jardinero", "jardín", "césped", "pasto", "poda", "árbol", "planta", "maleza",
                    "riego")
    ));

    // Orden de los datos: id, nombre, oficio, meses en Helpy, trabajos realizados,
    // trabajos exitosos, calificación (0 a 5), precio por hora ($), título SENESCYT.
    private static final List<Trabajador> TRABAJADORES = Collections.unmodifiableList(Arrays.asList(
            new Trabajador("a1", "Luis Guamán", "albanileria", 38, 214, 205, 4.8, 10, false),
            new Trabajador("a2", "Jorge Paredes", "albanileria", 20, 96, 90, 4.6, 9, false),
            new Trabajador("a3", "Segundo Quishpe", "albanileria", 64, 341, 330, 4.9, 12, true),
            new Trabajador("a4", "Wilson Chicaiza", "albanileria", 5, 14, 12, 4.2, 8, false),

            new Trabajador("c1", "Carlos Andrade", "carpinteria", 44, 187, 181, 4.9, 12, true),
            new Trabajador("c2", "Diego Toapanta", "carpinteria", 16, 63, 58, 4.5, 10, false),
            new Trabajador("c3", "Patricio Vera", "carpinteria", 29, 120, 111, 4.4, 9, false),
            new Trabajador("c4", "Andrea Sánchez", "carpinteria", 9, 31, 30, 4.8, 11, true),

            new Trabajador("f1", "Marco Villacís", "fontaneria", 52, 298, 291, 4.9, 14, true),
            new Trabajador("f2", "Fernando Cevallos", "fontaneria", 26, 142, 133, 4.6, 12, false),
            new Trabajador("f3", "Byron Tipán", "fontaneria", 11, 47, 43, 4.3, 10, false),
            new Trabajador("f4", "Ramiro Lema", "fontaneria", 3, 9, 8, 4.0, 9, false),

            new Trabajador("e1", "Gabriela Mora", "electricidad", 35, 176, 172, 4.9, 15, true),
            new Trabajador("e2", "Héctor Saltos", "electricidad", 47, 260, 246, 4.7, 13, true),
            new Trabajador("e3", "Kevin Simbaña", "electricidad", 13, 58, 53, 4.4, 11, false),
            new Trabajador("e4", "Édison Pilco", "electricidad", 7, 22, 20, 4.1, 10, false),

            new Trabajador("s1", "Washington Caiza", "soldadura", 58, 233, 225, 4.8, 15, true),
            new Trabajador("s2", "Fabián Morocho", "soldadura", 23, 88, 82, 4.5, 13, false),
            new Trabajador("s3", "Darwin Yánez", "soldadura", 10, 35, 31, 4.2, 12, false),
            new Trabajador("s4", "Ángel Tituaña", "soldadura", 4, 12, 11, 4.6, 11, false),

            new Trabajador("p1", "Rosa Cando", "pintura", 30, 139, 135, 4.8, 10, false),
            new Trabajador("p2", "Iván Herrera", "pintura", 42, 201, 189, 4.6, 9, false),
            new Trabajador("p3", "Lorena Guerrero", "pintura", 17, 70, 68, 4.9, 11, true),
            new Trabajador("p4", "Javier Montalvo", "pintura", 6, 19, 17, 4.3, 8, false),

            new Trabajador("r1", "Mauricio Ortega", "cerrajeria", 49, 412, 404, 4.9, 15, true),
            new Trabajador("r2", "Galo Freire", "cerrajeria", 21, 150, 141, 4.5, 12, false),
            new Trabajador("r3", "Paúl Jácome", "cerrajeria", 8, 41, 38, 4.4, 12, false),
            new Trabajador("r4", "Nelson Ayala", "cerrajeria", 2, 6, 6, 5.0, 10, false),

            new Trabajador("t1", "Silvia Benítez", "electrodomesticos", 33, 188, 181, 4.8, 16, true),
            new Trabajador("t2", "Raúl Espinoza", "electrodomesticos", 40, 230, 214, 4.5, 14, true),
            new Trabajador("t3", "Christian Loor", "electrodomesticos", 12, 55, 50, 4.3, 12, false),
            new Trabajador("t4", "Mónica Salazar", "electrodomesticos", 5, 17, 16, 4.7, 13, false),

            new Trabajador("j1", "Manuel Tixi", "jardineria", 27, 120, 117, 4.9, 8, false),
            new Trabajador("j2", "Verónica Ruiz", "jardineria", 15, 64, 62, 4.8, 9, false),
            new Trabajador("j3", "Hugo Narváez", "jardineria", 36, 150, 139, 4.4, 8, false),
            new Trabajador("j4", "Santiago Calle", "jardineria", 1, 3, 3, 4.7, 7, false)
    ));

    private Repositorio() {
    }

    public static List<Oficio> getOficios() {
        return OFICIOS;
    }

    /** El oficio con ese id, o null si no existe. */
    public static Oficio buscarOficio(String id) {
        for (Oficio oficio : OFICIOS) {
            if (oficio.getId().equals(id)) {
                return oficio;
            }
        }
        return null;
    }

    /** Los trabajadores de un oficio, en una lista nueva que se puede ordenar. */
    public static List<Trabajador> trabajadoresDe(String oficioId) {
        List<Trabajador> lista = new ArrayList<>();
        for (Trabajador trabajador : TRABAJADORES) {
            if (trabajador.getOficioId().equals(oficioId)) {
                lista.add(trabajador);
            }
        }
        return lista;
    }

    /** El trabajador con ese id, o null si no existe. */
    public static Trabajador buscarTrabajador(String id) {
        for (Trabajador trabajador : TRABAJADORES) {
            if (trabajador.getId().equals(id)) {
                return trabajador;
            }
        }
        return null;
    }

    public static List<Trabajador> getTrabajadores() {
        return TRABAJADORES;
    }
}
