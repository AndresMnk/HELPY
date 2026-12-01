package com.helpy.app.ui;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import com.helpy.app.modelo.Trabajador;

/** Círculos de colores con las iniciales de cada trabajador. */
public final class Avatares {

    /** Colores de los círculos. Cada nombre siempre recibe el mismo color. */
    private static final int[] COLORES = {
            Color.parseColor("#1565C0"),
            Color.parseColor("#2E7D32"),
            Color.parseColor("#6A1B9A"),
            Color.parseColor("#C62828"),
            Color.parseColor("#EF6C00"),
            Color.parseColor("#00838F"),
            Color.parseColor("#AD1457"),
            Color.parseColor("#4E342E")
    };

    private Avatares() {
    }

    public static void mostrar(TextView avatar, Trabajador trabajador) {
        avatar.setText(trabajador.getIniciales());
        pintar(avatar, colorDe(trabajador.getNombre()));
    }

    static int colorDe(String nombre) {
        int indice = (nombre.hashCode() & 0x7fffffff) % COLORES.length;
        return COLORES[indice];
    }

    private static void pintar(View vista, int color) {
        vista.setBackgroundTintList(ColorStateList.valueOf(color));
    }
}
