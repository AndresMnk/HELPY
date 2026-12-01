package com.helpy.app.logica;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Pruebas de los textos que se muestran en las tarjetas. */
public class FormatosTest {

    @Test
    public void tiempoEnHelpy() {
        assertEquals("Nuevo en Helpy", Formatos.tiempoEnHelpy(0));
        assertEquals("1 mes en Helpy", Formatos.tiempoEnHelpy(1));
        assertEquals("5 meses en Helpy", Formatos.tiempoEnHelpy(5));
        assertEquals("1 año en Helpy", Formatos.tiempoEnHelpy(12));
        assertEquals("1 año y 1 mes en Helpy", Formatos.tiempoEnHelpy(13));
        assertEquals("3 años y 2 meses en Helpy", Formatos.tiempoEnHelpy(38));
        assertEquals("2 años en Helpy", Formatos.tiempoEnHelpy(24));
    }

    @Test
    public void calificacionConComaDecimal() {
        assertEquals("4,8", Formatos.calificacion(4.8));
        assertEquals("5,0", Formatos.calificacion(5));
    }

    @Test
    public void precio() {
        assertEquals("$12", Formatos.precio(12));
    }
}
