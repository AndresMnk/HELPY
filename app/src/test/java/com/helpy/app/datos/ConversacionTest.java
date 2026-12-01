package com.helpy.app.datos;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.helpy.app.modelo.Mensaje;
import com.helpy.app.modelo.Trabajador;

import org.junit.Test;

/** Pruebas del chat simulado. */
public class ConversacionTest {

    private final Trabajador carlos = Repositorio.buscarTrabajador("c1");

    @Test
    public void primeroSaludaYLuegoResponde() {
        Conversacion chat = new Conversacion();
        assertTrue(chat.tieneRespuestaPendiente());

        Mensaje saludo = chat.responder(carlos, 0);
        assertEquals(Mensaje.Tipo.RECIBIDO, saludo.getTipo());
        assertTrue(saludo.getTexto().contains("Carlos"));
        assertFalse(chat.tieneRespuestaPendiente());
        assertNull(chat.responder(carlos, 0));

        chat.agregarEnviado("¿Cuánto cobras?", 1);
        assertTrue(chat.tieneRespuestaPendiente());
        assertTrue(chat.responder(carlos, 2).getTexto().contains("$" + carlos.getPrecioPorHora()));
        assertEquals(3, chat.getMensajes().size());
    }

    @Test
    public void respondeAunqueEscribasAntesDelSaludo() {
        Conversacion chat = new Conversacion();
        chat.agregarEnviado("Hola, ¿puedes venir mañana?", 0);
        assertTrue(chat.responder(carlos, 1).getTexto().startsWith("¡Hola! Soy Carlos"));
        assertTrue(chat.tieneRespuestaPendiente());
        assertTrue(chat.responder(carlos, 2).getTexto().contains("mañana"));
        assertFalse(chat.tieneRespuestaPendiente());
    }

    @Test
    public void respuestasSegunElMensaje() {
        assertTrue(ChatSimulado.responder("Te paso la dirección", carlos, 0).contains("dirección"));
        assertTrue(ChatSimulado.responder("Muchas gracias", carlos, 0).contains("gusto"));
        String general = ChatSimulado.responder("La puerta del baño", carlos, 0);
        assertEquals(general, ChatSimulado.responder("Otra cosa", carlos, 3));   // se repiten cada 3
    }
}
