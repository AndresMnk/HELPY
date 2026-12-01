package com.helpy.app.modelo;

import java.util.Locale;

/** Un trabajador que ofrece su oficio en Helpy. */
public final class Trabajador {

    private final String id;
    private final String nombre;
    private final String oficioId;
    private final int mesesEnHelpy;
    private final int trabajosRealizados;
    private final int trabajosExitosos;
    private final double calificacion;
    private final int precioPorHora;
    private final boolean tituloSenescyt;

    public Trabajador(String id, String nombre, String oficioId, int mesesEnHelpy,
                      int trabajosRealizados, int trabajosExitosos, double calificacion,
                      int precioPorHora, boolean tituloSenescyt) {
        if (trabajosExitosos < 0 || trabajosExitosos > trabajosRealizados) {
            throw new IllegalArgumentException("Los trabajos exitosos no pueden superar a los realizados: " + nombre);
        }
        if (calificacion < 0 || calificacion > 5) {
            throw new IllegalArgumentException("La calificación va de 0 a 5: " + nombre);
        }
        this.id = id;
        this.nombre = nombre;
        this.oficioId = oficioId;
        this.mesesEnHelpy = mesesEnHelpy;
        this.trabajosRealizados = trabajosRealizados;
        this.trabajosExitosos = trabajosExitosos;
        this.calificacion = calificacion;
        this.precioPorHora = precioPorHora;
        this.tituloSenescyt = tituloSenescyt;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getOficioId() {
        return oficioId;
    }

    public int getMesesEnHelpy() {
        return mesesEnHelpy;
    }

    public int getTrabajosRealizados() {
        return trabajosRealizados;
    }

    public int getTrabajosExitosos() {
        return trabajosExitosos;
    }

    /** Calificación de 0 a 5 estrellas. */
    public double getCalificacion() {
        return calificacion;
    }

    /** Precio por hora en dólares. */
    public int getPrecioPorHora() {
        return precioPorHora;
    }

    public boolean tieneTituloSenescyt() {
        return tituloSenescyt;
    }

    /** Porcentaje de trabajos exitosos, redondeado. Es 0 si todavía no tiene trabajos. */
    public int getPorcentajeExito() {
        if (trabajosRealizados == 0) {
            return 0;
        }
        return (int) Math.round(trabajosExitosos * 100.0 / trabajosRealizados);
    }

    /** Primer nombre, para el saludo del chat: "Carlos". */
    public String getPrimerNombre() {
        return nombre.trim().split("\\s+")[0];
    }

    /** Iniciales del primer nombre y del último apellido, para el círculo: "CA". */
    public String getIniciales() {
        String[] partes = nombre.trim().split("\\s+");
        String iniciales = partes[0].substring(0, 1);
        if (partes.length > 1) {
            iniciales += partes[partes.length - 1].substring(0, 1);
        }
        return iniciales.toUpperCase(Locale.ROOT);
    }
}
