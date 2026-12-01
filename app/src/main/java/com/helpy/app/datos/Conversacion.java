package com.helpy.app.datos;

import com.helpy.app.modelo.Mensaje;
import com.helpy.app.modelo.Trabajador;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Los mensajes de un chat con un trabajador.
 * El trabajador saluda primero y después responde cada mensaje del cliente, uno por uno.
 */
public final class Conversacion {

    private final List<Mensaje> mensajes = new ArrayList<>();
    private final ArrayDeque<String> porResponder = new ArrayDeque<>();
    private boolean saludoEnviado;
    private int respuestas;

    public List<Mensaje> getMensajes() {
        return Collections.unmodifiableList(mensajes);
    }

    public boolean estaVacia() {
        return mensajes.isEmpty();
    }

    public Mensaje agregarAviso(String texto, long hora) {
        return agregar(new Mensaje(Mensaje.Tipo.SISTEMA, texto, hora));
    }

    /** Mensaje del cliente: queda en la fila para que el trabajador lo responda. */
    public Mensaje agregarEnviado(String texto, long hora) {
        porResponder.add(texto);
        return agregar(new Mensaje(Mensaje.Tipo.ENVIADO, texto, hora));
    }

    /** true si el trabajador todavía no saludó o tiene mensajes sin responder. */
    public boolean tieneRespuestaPendiente() {
        return !saludoEnviado || !porResponder.isEmpty();
    }

    /** Agrega la siguiente respuesta del trabajador: primero el saludo, luego una por cada mensaje. */
    public Mensaje responder(Trabajador trabajador, long hora) {
        String texto;
        if (!saludoEnviado) {
            saludoEnviado = true;
            texto = ChatSimulado.saludo(trabajador);
        } else if (!porResponder.isEmpty()) {
            texto = ChatSimulado.responder(porResponder.poll(), trabajador, respuestas);
            respuestas++;
        } else {
            return null;
        }
        return agregar(new Mensaje(Mensaje.Tipo.RECIBIDO, texto, hora));
    }

    private Mensaje agregar(Mensaje mensaje) {
        mensajes.add(mensaje);
        return mensaje;
    }
}
