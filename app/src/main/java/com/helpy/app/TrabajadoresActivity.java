package com.helpy.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import com.helpy.app.datos.Repositorio;
import com.helpy.app.modelo.Oficio;
import com.helpy.app.modelo.Trabajador;
import com.helpy.app.ui.Pantalla;
import com.helpy.app.ui.TrabajadorAdapter;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Lista de trabajadores del oficio elegido y confirmación para contratar. */
public class TrabajadoresActivity extends Activity {

    public static final String EXTRA_OFICIO_ID = "com.helpy.app.OFICIO_ID";

    private static final int ORDEN_CALIFICACION = 0;
    private static final int ORDEN_PRECIO = 1;
    private static final int ORDEN_TRABAJOS = 2;

    /** Para volver a mostrar la pregunta si se gira el celular mientras está abierta. */
    private static final String ESTADO_POR_CONTRATAR = "porContratar";

    private List<Trabajador> trabajadores;
    private TrabajadorAdapter adaptador;
    private AlertDialog dialogo;
    private Trabajador porContratar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Oficio oficio = Repositorio.buscarOficio(getIntent().getStringExtra(EXTRA_OFICIO_ID));
        if (oficio == null) {
            finish();
            return;
        }
        setContentView(R.layout.activity_trabajadores);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), findViewById(R.id.cabecera));
        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());

        trabajadores = Repositorio.trabajadoresDe(oficio.getId());
        ((TextView) findViewById(R.id.tituloOficio)).setText(
                getString(R.string.titulo_oficio, oficio.getIcono(), oficio.getNombre()));
        ((TextView) findViewById(R.id.subtitulo)).setText(getResources().getQuantityString(
                R.plurals.trabajadores_disponibles, trabajadores.size(), trabajadores.size()));

        adaptador = new TrabajadorAdapter(this);
        ListView lista = (ListView) findViewById(R.id.listaTrabajadores);
        lista.setAdapter(adaptador);
        lista.setOnItemClickListener((padre, vista, posicion, id) -> confirmarContratacion(adaptador.getItem(posicion)));

        prepararOrden();

        if (savedInstanceState != null) {
            Trabajador pendiente = Repositorio.buscarTrabajador(savedInstanceState.getString(ESTADO_POR_CONTRATAR));
            if (pendiente != null) {
                confirmarContratacion(pendiente);
            }
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        if (dialogo != null && dialogo.isShowing()) {
            estado.putString(ESTADO_POR_CONTRATAR, porContratar.getId());
        }
    }

    /** La lista desplegable "Ordenar por". Al elegir una opción, se reordena la lista. */
    private void prepararOrden() {
        Spinner spinner = (Spinner) findViewById(R.id.spinnerOrden);
        ArrayAdapter<CharSequence> opciones = ArrayAdapter.createFromResource(
                this, R.array.opciones_orden, R.layout.item_spinner);
        opciones.setDropDownViewResource(R.layout.item_spinner_opcion);
        spinner.setAdapter(opciones);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> padre, View vista, int posicion, long id) {
                ordenar(posicion);
            }

            @Override
            public void onNothingSelected(AdapterView<?> padre) {
            }
        });
        ordenar(spinner.getSelectedItemPosition());
    }

    private void ordenar(int criterio) {
        Comparator<Trabajador> comparador;
        if (criterio == ORDEN_PRECIO) {
            comparador = (a, b) -> a.getPrecioPorHora() != b.getPrecioPorHora()
                    ? Integer.compare(a.getPrecioPorHora(), b.getPrecioPorHora())
                    : Double.compare(b.getCalificacion(), a.getCalificacion());
        } else if (criterio == ORDEN_TRABAJOS) {
            comparador = (a, b) -> Integer.compare(b.getTrabajosRealizados(), a.getTrabajosRealizados());
        } else {
            comparador = (a, b) -> a.getCalificacion() != b.getCalificacion()
                    ? Double.compare(b.getCalificacion(), a.getCalificacion())
                    : Integer.compare(b.getPorcentajeExito(), a.getPorcentajeExito());
        }
        Collections.sort(trabajadores, comparador);
        adaptador.mostrar(trabajadores);
    }

    /** Pregunta "¿Estás de acuerdo con contratar a ...?" con las opciones Sí y No. */
    private void confirmarContratacion(final Trabajador trabajador) {
        porContratar = trabajador;
        dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.confirmar_titulo)
                .setMessage(getString(R.string.confirmar_mensaje, trabajador.getNombre()))
                .setPositiveButton(R.string.si, (d, boton) -> abrirChat(trabajador))
                .setNegativeButton(R.string.no, null)
                .show();
    }

    private void abrirChat(Trabajador trabajador) {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra(ChatActivity.EXTRA_TRABAJADOR_ID, trabajador.getId());
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        if (dialogo != null && dialogo.isShowing()) {
            dialogo.dismiss();
        }
        super.onDestroy();
    }
}
