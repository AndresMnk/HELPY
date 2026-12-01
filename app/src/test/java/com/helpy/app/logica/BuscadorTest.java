package com.helpy.app.logica;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.helpy.app.datos.Repositorio;
import com.helpy.app.modelo.Oficio;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/** Pruebas del buscador de oficios. */
public class BuscadorTest {

    private static List<String> ids(String consulta) {
        List<String> ids = new ArrayList<>();
        for (Oficio oficio : Buscador.buscar(Repositorio.getOficios(), consulta)) {
            ids.add(oficio.getId());
        }
        return ids;
    }

    @Test
    public void sinTextoMuestraTodosEnOrden() {
        List<String> todos = ids("");
        assertEquals(Repositorio.getOficios().size(), todos.size());
        assertEquals("albanileria", todos.get(0));
        assertEquals(todos, ids("   "));
        assertEquals(todos, ids("necesito ayuda"));   // solo palabras vacías
    }

    @Test
    public void encuentraPorProblema() {
        assertEquals("fontaneria", ids("Fuga de agua").get(0));
        assertEquals("electricidad", ids("Se fue la luz").get(0));
        assertEquals("electrodomesticos", ids("La lavadora no prende").get(0));
        assertEquals("cerrajeria", ids("Cerradura trabada").get(0));
        assertEquals("soldadura", ids("Reja rota").get(0));
        assertTrue(ids("Grieta en la pared").contains("albanileria"));
    }

    @Test
    public void ignoraTildesMayusculasYPlurales() {
        assertTrue(ids("ALBANILERIA").contains("albanileria"));
        assertTrue(ids("tuberías").contains("fontaneria"));
        assertTrue(ids("electricista").contains("electricidad"));
        assertTrue(ids("tub").contains("fontaneria"));   // mientras se escribe
    }

    @Test
    public void unaPalabraPuedeTenerVariosOficios() {
        List<String> puerta = ids("puerta");
        assertTrue(puerta.contains("carpinteria"));
        assertTrue(puerta.contains("cerrajeria"));
        assertTrue(puerta.contains("soldadura"));
    }

    @Test
    public void sinCoincidencias() {
        assertTrue(ids("xyzw").isEmpty());
    }

    @Test
    public void todasLasSugerenciasEncuentranAlgo() {
        String[] sugerencias = {"Fuga de agua", "Se fue la luz", "Puerta dañada", "Grieta en la pared",
                "Reja rota", "Cerradura trabada", "La lavadora no prende"};
        for (String sugerencia : sugerencias) {
            assertFalse(sugerencia, ids(sugerencia).isEmpty());
        }
    }
}
