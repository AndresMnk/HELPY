package com.helpy.app.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RatingBar;
import android.widget.TextView;

import com.helpy.app.R;
import com.helpy.app.logica.Formatos;
import com.helpy.app.modelo.Trabajador;

import java.util.ArrayList;
import java.util.List;

/** Muestra cada trabajador como una tarjeta con sus datos y su precio por hora. */
public class TrabajadorAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final int colorExito;
    private List<Trabajador> trabajadores = new ArrayList<>();

    public TrabajadorAdapter(Context contexto) {
        inflater = LayoutInflater.from(contexto);
        colorExito = contexto.getColor(R.color.verde);
    }

    public void mostrar(List<Trabajador> nuevos) {
        trabajadores = new ArrayList<>(nuevos);
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return trabajadores.size();
    }

    @Override
    public Trabajador getItem(int posicion) {
        return trabajadores.get(posicion);
    }

    @Override
    public long getItemId(int posicion) {
        return posicion;
    }

    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {
        Tarjeta tarjeta;
        if (vista == null) {
            vista = inflater.inflate(R.layout.item_trabajador, padre, false);
            tarjeta = new Tarjeta(vista);
            vista.setTag(tarjeta);
        } else {
            tarjeta = (Tarjeta) vista.getTag();
        }
        Trabajador trabajador = getItem(posicion);
        Resources recursos = vista.getResources();

        Avatares.mostrar(tarjeta.avatar, trabajador);
        tarjeta.nombre.setText(trabajador.getNombre());
        tarjeta.insignia.setVisibility(trabajador.tieneTituloSenescyt() ? View.VISIBLE : View.GONE);

        String calificacion = Formatos.calificacion(trabajador.getCalificacion());
        tarjeta.estrellas.setRating((float) trabajador.getCalificacion());
        tarjeta.estrellas.setContentDescription(recursos.getString(R.string.calificacion_descripcion, calificacion));
        tarjeta.calificacion.setText(calificacion);

        tarjeta.tiempo.setText(Formatos.tiempoEnHelpy(trabajador.getMesesEnHelpy()));
        tarjeta.trabajos.setText(textoTrabajos(recursos, trabajador));
        tarjeta.precio.setText(Formatos.precio(trabajador.getPrecioPorHora()));
        return vista;
    }

    /** "128 trabajos realizados · 96 % exitosos", con el porcentaje en verde. */
    private CharSequence textoTrabajos(Resources recursos, Trabajador trabajador) {
        int realizados = trabajador.getTrabajosRealizados();
        String trabajos = recursos.getQuantityString(R.plurals.trabajos_realizados, realizados, realizados);
        String exito = recursos.getString(R.string.porcentaje_exito, trabajador.getPorcentajeExito());
        SpannableString texto = new SpannableString(trabajos + " · " + exito);
        int inicio = texto.length() - exito.length();
        texto.setSpan(new ForegroundColorSpan(colorExito), inicio, texto.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        texto.setSpan(new StyleSpan(Typeface.BOLD), inicio, texto.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return texto;
    }

    private static final class Tarjeta {
        final TextView avatar;
        final TextView nombre;
        final TextView insignia;
        final RatingBar estrellas;
        final TextView calificacion;
        final TextView tiempo;
        final TextView trabajos;
        final TextView precio;

        Tarjeta(View vista) {
            avatar = (TextView) vista.findViewById(R.id.avatar);
            nombre = (TextView) vista.findViewById(R.id.nombre);
            insignia = (TextView) vista.findViewById(R.id.insignia);
            estrellas = (RatingBar) vista.findViewById(R.id.estrellas);
            calificacion = (TextView) vista.findViewById(R.id.calificacion);
            tiempo = (TextView) vista.findViewById(R.id.tiempo);
            trabajos = (TextView) vista.findViewById(R.id.trabajos);
            precio = (TextView) vista.findViewById(R.id.precio);
        }
    }
}
