package com.helpy.app.logica;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Pruebas de las reglas del formulario de registro. */
public class ValidacionesTest {

    @Test
    public void cedulasValidas() {
        assertTrue(Validaciones.cedulaValida("1710034065"));
        assertTrue(Validaciones.cedulaValida("0926687856"));
        assertTrue(Validaciones.cedulaValida("0101010106"));
        assertTrue(Validaciones.cedulaValida("3012345678"));   // ecuatorianos en el exterior
        assertTrue(Validaciones.cedulaValida(" 2409876543 ")); // con espacios alrededor
    }

    @Test
    public void cedulasInvalidas() {
        assertFalse(Validaciones.cedulaValida("1710034064"));  // dígito verificador incorrecto
        assertFalse(Validaciones.cedulaValida("2510034065"));  // provincia 25 no existe
        assertFalse(Validaciones.cedulaValida("1760034065"));  // tercer dígito 6
        assertFalse(Validaciones.cedulaValida("171003406"));   // 9 dígitos
        assertFalse(Validaciones.cedulaValida("17100340AB"));
        assertFalse(Validaciones.cedulaValida(""));
        assertFalse(Validaciones.cedulaValida(null));
    }

    @Test
    public void celulares() {
        assertTrue(Validaciones.celularValido("0991234567"));
        assertTrue(Validaciones.celularValido("099 123 4567"));
        assertFalse(Validaciones.celularValido("0812345678"));
        assertFalse(Validaciones.celularValido("09912345"));
        assertFalse(Validaciones.celularValido("0991234567890"));
    }

    @Test
    public void correos() {
        assertTrue(Validaciones.correoValido("maria.perez@gmail.com"));
        assertTrue(Validaciones.correoValido("luis_g@correo.edu.ec"));
        assertFalse(Validaciones.correoValido("maria@correo"));
        assertFalse(Validaciones.correoValido("@correo.com"));
        assertFalse(Validaciones.correoValido("maria perez@correo.com"));
    }

    @Test
    public void nombres() {
        assertTrue(Validaciones.nombresValidos("María José Pérez"));
        assertTrue(Validaciones.nombresValidos("  Ana   Lucía  "));
        assertFalse(Validaciones.nombresValidos("Andrés"));
        assertFalse(Validaciones.nombresValidos("Juan 123"));
        assertFalse(Validaciones.nombresValidos(""));
    }

    @Test
    public void ubicaciones() {
        assertTrue(Validaciones.ubicacionValida("Quito, La Carolina"));
        assertFalse(Validaciones.ubicacionValida("  "));
    }
}
