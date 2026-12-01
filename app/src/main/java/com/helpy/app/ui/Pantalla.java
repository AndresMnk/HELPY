package com.helpy.app.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/** Ayudas para las pantallas de Helpy. */
public final class Pantalla {

    private Pantalla() {
    }

    /**
     * Desde Android 15, las apps dibujan detrás de la barra de estado y de la barra de navegación.
     * Este método deja el espacio que ocupan: la cabecera azul crece hacia arriba (así la barra de
     * estado queda azul) y la pantalla deja espacio abajo para la barra de navegación y el teclado.
     * En versiones anteriores de Android el sistema ya deja ese espacio y aquí no cambia nada.
     *
     * @param raiz     la vista principal de la pantalla
     * @param cabecera la cabecera azul, o null si la pantalla no tiene
     */
    @SuppressWarnings("deprecation")
    public static void ajustarBordes(final View raiz, final View cabecera) {
        final int raizIzquierda = raiz.getPaddingLeft();
        final int raizArriba = raiz.getPaddingTop();
        final int raizDerecha = raiz.getPaddingRight();
        final int raizAbajo = raiz.getPaddingBottom();
        final int cabeceraArriba = cabecera != null ? cabecera.getPaddingTop() : 0;

        raiz.setOnApplyWindowInsetsListener((vista, bordes) -> {
            int arriba = bordes.getSystemWindowInsetTop();
            if (cabecera != null) {
                cabecera.setPadding(cabecera.getPaddingLeft(), cabeceraArriba + arriba,
                        cabecera.getPaddingRight(), cabecera.getPaddingBottom());
                arriba = 0;
            }
            vista.setPadding(raizIzquierda + bordes.getSystemWindowInsetLeft(),
                    raizArriba + arriba,
                    raizDerecha + bordes.getSystemWindowInsetRight(),
                    raizAbajo + bordes.getSystemWindowInsetBottom());
            return bordes;
        });
        raiz.requestApplyInsets();
    }

    /** Oculta el teclado de la pantalla. */
    public static void ocultarTeclado(Activity actividad) {
        View enfocada = actividad.getCurrentFocus();
        if (enfocada == null) {
            return;
        }
        InputMethodManager teclado = (InputMethodManager) actividad.getSystemService(Context.INPUT_METHOD_SERVICE);
        if (teclado != null) {
            teclado.hideSoftInputFromWindow(enfocada.getWindowToken(), 0);
        }
    }
}
