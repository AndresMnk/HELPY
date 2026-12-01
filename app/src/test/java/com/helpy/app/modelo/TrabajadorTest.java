package com.helpy.app.modelo;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Pruebas de los datos que se calculan para cada trabajador. */
public class TrabajadorTest {

    @Test
    public void porcentajeDeTrabajosExitosos() {
        assertEquals(96, nuevo(214, 205).getPorcentajeExito());   // 95,8 % se redondea a 96 %
        assertEquals(100, nuevo(6, 6).getPorcentajeExito());
        assertEquals(0, nuevo(0, 0).getPorcentajeExito());
    }

    @Test
    public void inicialesYPrimerNombre() {
        Trabajador t = new Trabajador("x", "María Fernanda Ortiz", "pintura", 1, 1, 1, 5, 10, false);
        assertEquals("MO", t.getIniciales());
        assertEquals("María", t.getPrimerNombre());
        assertEquals("ÁT", new Trabajador("y", "Ángel Tituaña", "soldadura", 1, 1, 1, 5, 10, false).getIniciales());
    }

    @Test(expected = IllegalArgumentException.class)
    public void noAceptaMasExitosQueTrabajos() {
        nuevo(10, 11);
    }

    private static Trabajador nuevo(int realizados, int exitosos) {
        return new Trabajador("t", "Ana Pérez", "pintura", 12, realizados, exitosos, 4.5, 10, false);
    }
}
