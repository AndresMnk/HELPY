package com.helpy.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.helpy.app.datos.Repositorio;
import com.helpy.app.logica.Buscador;
import com.helpy.app.modelo.Oficio;
import com.helpy.app.ui.OficioAdapter;
import com.helpy.app.ui.Pantalla;

import java.util.List;

/** Necesito Ayuda: busca un oficio por su nombre o por el problema que hay en casa. */
public class BuscarOficioActivity extends Activity {

    private EditText campoBusqueda;
    private View botonLimpiar;
    private TextView textoResultados;
    private TextView sinResultados;
    private OficioAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_oficio);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), findViewById(R.id.cabecera));

        campoBusqueda = (EditText) findViewById(R.id.campoBusqueda);
        botonLimpiar = findViewById(R.id.botonLimpiar);
        textoResultados = (TextView) findViewById(R.id.textoResultados);
        sinResultados = (TextView) findViewById(R.id.sinResultados);

        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());
        botonLimpiar.setOnClickListener(v -> campoBusqueda.setText(""));

        adaptador = new OficioAdapter(this);
        ListView lista = (ListView) findViewById(R.id.listaOficios);
        lista.setAdapter(adaptador);
        lista.setOnItemClickListener((padre, vista, posicion, id) -> abrirTrabajadores(adaptador.getItem(posicion)));

        // Cada letra que se escribe vuelve a filtrar la lista.
        campoBusqueda.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int inicio, int cantidad, int despues) {
            }

            @Override
            public void onTextChanged(CharSequence s, int inicio, int antes, int cantidad) {
            }

            @Override
            public void afterTextChanged(Editable texto) {
                filtrar(texto.toString());
            }
        });
        campoBusqueda.setOnEditorActionListener((v, accion, evento) -> {
            if (accion == EditorInfo.IME_ACTION_SEARCH) {
                Pantalla.ocultarTeclado(this);
                return true;
            }
            return false;
        });

        crearSugerencias();
        filtrar(campoBusqueda.getText().toString());
    }

    /** Muestra los oficios que coinciden con lo escrito. */
    private void filtrar(String consulta) {
        List<Oficio> resultado = Buscador.buscar(Repositorio.getOficios(), consulta);
        adaptador.mostrar(resultado);

        boolean sinTexto = consulta.trim().isEmpty();
        botonLimpiar.setVisibility(sinTexto ? View.GONE : View.VISIBLE);
        if (sinTexto) {
            textoResultados.setText(R.string.buscar_todos);
        } else {
            textoResultados.setText(getResources().getQuantityString(
                    R.plurals.oficios_encontrados, resultado.size(), resultado.size()));
        }

        if (resultado.isEmpty()) {
            sinResultados.setText(getString(R.string.buscar_sin_resultados, consulta.trim()));
            sinResultados.setVisibility(View.VISIBLE);
        } else {
            sinResultados.setVisibility(View.GONE);
        }
    }

    /** Crea los botones de problemas comunes; al tocar uno, se escribe en el buscador. */
    private void crearSugerencias() {
        LinearLayout contenedor = (LinearLayout) findViewById(R.id.contenedorSugerencias);
        for (final String sugerencia : getResources().getStringArray(R.array.sugerencias)) {
            TextView chip = (TextView) getLayoutInflater().inflate(R.layout.item_sugerencia, contenedor, false);
            chip.setText(sugerencia);
            chip.setOnClickListener(v -> {
                campoBusqueda.setText(sugerencia);
                campoBusqueda.setSelection(sugerencia.length());
                Pantalla.ocultarTeclado(this);
            });
            contenedor.addView(chip);
        }
    }

    private void abrirTrabajadores(Oficio oficio) {
        Intent intent = new Intent(this, TrabajadoresActivity.class);
        intent.putExtra(TrabajadoresActivity.EXTRA_OFICIO_ID, oficio.getId());
        startActivity(intent);
    }
}
