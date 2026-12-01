package com.helpy.app.modelo;

/** Un mensaje del chat. */
public final class Mensaje {

    /** Quién escribió el mensaje. */
    public enum Tipo {
        /** El cliente (se muestra a la derecha, en azul). */
        ENVIADO,
        /** El trabajador (se muestra a la izquierda, en blanco). */
        RECIBIDO,
        /** Un aviso de Helpy (se muestra en el centro). */
        SISTEMA
    }

    private final Tipo tipo;
    private final String texto;
    private final long hora;

    public Mensaje(Tipo tipo, String texto, long hora) {
        this.tipo = tipo;
        this.texto = texto;
        this.hora = hora;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getTexto() {
        return texto;
    }

    /** Momento del mensaje en milisegundos (System.currentTimeMillis()). */
    public long getHora() {
        return hora;
    }
}
