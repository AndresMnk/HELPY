package com.helpy.app.modelo;

/**
 * Un oficio que se puede contratar en Helpy, por ejemplo Fontanería.
 * Las palabras clave sirven para encontrarlo escribiendo un problema ("fuga", "tubería").
 */
public final class Oficio {

    private final String id;
    private final String nombre;
    private final String icono;
    private final String descripcion;
    private final String[] palabrasClave;

    public Oficio(String id, String nombre, String icono, String descripcion, String... palabrasClave) {
        this.id = id;
        this.nombre = nombre;
        this.icono = icono;
        this.descripcion = descripcion;
        this.palabrasClave = palabrasClave.clone();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    /** Emoji que se muestra junto al nombre. */
    public String getIcono() {
        return icono;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String[] getPalabrasClave() {
        return palabrasClave.clone();
    }
}
