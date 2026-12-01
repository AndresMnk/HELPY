package com.helpy.app.datos;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.helpy.app.modelo.Oficio;
import com.helpy.app.modelo.Trabajador;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

/** Revisa que los datos de ejemplo estén completos y sean coherentes. */
public class RepositorioTest {

    @Test
    public void cadaOficioTieneTrabajadores() {
        for (Oficio oficio : Repositorio.getOficios()) {
            assertFalse(oficio.getNombre() + " no tiene trabajadores",
                    Repositorio.trabajadoresDe(oficio.getId()).isEmpty());
        }
    }

    @Test
    public void idsUnicosYDatosValidos() {
        Set<String> ids = new HashSet<>();
        for (Trabajador t : Repositorio.getTrabajadores()) {
            assertTrue("id repetido: " + t.getId(), ids.add(t.getId()));
            assertNotNull("oficio inexistente: " + t.getOficioId(), Repositorio.buscarOficio(t.getOficioId()));
            assertTrue(t.getCalificacion() >= 0 && t.getCalificacion() <= 5);
            assertTrue(t.getPrecioPorHora() > 0);
            assertTrue(t.getMesesEnHelpy() > 0);
        }
        Set<String> idsOficios = new HashSet<>();
        for (Oficio oficio : Repositorio.getOficios()) {
            assertTrue(idsOficios.add(oficio.getId()));
        }
    }

    @Test
    public void busquedasPorId() {
        assertEquals("Carlos Andrade", Repositorio.buscarTrabajador("c1").getNombre());
        assertNull(Repositorio.buscarTrabajador("no-existe"));
        assertNull(Repositorio.buscarOficio("no-existe"));
    }
}
