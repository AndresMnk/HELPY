package com.helpy.app.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.helpy.app.R;
import com.helpy.app.datos.Repositorio;
import com.helpy.app.modelo.Oficio;

import java.util.ArrayList;
import java.util.List;

/** Muestra los oficios en la lista del buscador (una tarjeta por oficio). */
public class OficioAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private List<Oficio> oficios = new ArrayList<>();

    public OficioAdapter(Context contexto) {
        inflater = LayoutInflater.from(contexto);
    }

    /** Cambia los oficios que se muestran (por ejemplo, al escribir en el buscador). */
    public void mostrar(List<Oficio> nuevos) {
        oficios = new ArrayList<>(nuevos);
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return oficios.size();
    }

    @Override
    public Oficio getItem(int posicion) {
        return oficios.get(posicion);
    }

    @Override
    public long getItemId(int posicion) {
        return posicion;
    }

    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {
        Fila fila;
        if (vista == null) {
            vista = inflater.inflate(R.layout.item_oficio, padre, false);
            fila = new Fila(vista);
            vista.setTag(fila);
        } else {
            fila = (Fila) vista.getTag();
        }
        Oficio oficio = getItem(posicion);
        int disponibles = Repositorio.trabajadoresDe(oficio.getId()).size();
        fila.icono.setText(oficio.getIcono());
        fila.nombre.setText(oficio.getNombre());
        fila.descripcion.setText(oficio.getDescripcion());
        fila.disponibles.setText(vista.getResources().getQuantityString(
                R.plurals.trabajadores_disponibles, disponibles, disponibles));
        return vista;
    }

    /** Guarda las vistas de una fila para no buscarlas cada vez. */
    private static final class Fila {
        final TextView icono;
        final TextView nombre;
        final TextView descripcion;
        final TextView disponibles;

        Fila(View vista) {
            icono = (TextView) vista.findViewById(R.id.icono);
            nombre = (TextView) vista.findViewById(R.id.nombre);
            descripcion = (TextView) vista.findViewById(R.id.descripcion);
            disponibles = (TextView) vista.findViewById(R.id.disponibles);
        }
    }
}
