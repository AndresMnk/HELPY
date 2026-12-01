package com.helpy.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;

import com.helpy.app.logica.Validaciones;
import com.helpy.app.ui.Pantalla;

/**
 * Ofrezco Ayuda: formulario con los datos del prestador (nombres, cédula, celular, correo y ubicación)
 * y la pregunta sobre el título registrado en SENESCYT.
 */
public class RegistroActivity extends Activity {

    /** Para volver a mostrar la pregunta si se gira el celular mientras está abierta. */
    private static final String ESTADO_PREGUNTA = "preguntaAbierta";

    private EditText campoNombres;
    private EditText campoCedula;
    private EditText campoCelular;
    private EditText campoCorreo;
    private EditText campoUbicacion;
    private AlertDialog dialogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), findViewById(R.id.cabecera));
        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());

        campoNombres = prepararCampo(R.id.campoNombres, R.id.errorNombres);
        campoCedula = prepararCampo(R.id.campoCedula, R.id.errorCedula);
        campoCelular = prepararCampo(R.id.campoCelular, R.id.errorCelular);
        campoCorreo = prepararCampo(R.id.campoCorreo, R.id.errorCorreo);
        campoUbicacion = prepararCampo(R.id.campoUbicacion, R.id.errorUbicacion);

        findViewById(R.id.botonContinuar).setOnClickListener(v -> continuar());

        if (savedInstanceState != null && savedInstanceState.getBoolean(ESTADO_PREGUNTA)) {
            preguntarTitulo();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        estado.putBoolean(ESTADO_PREGUNTA, dialogo != null && dialogo.isShowing());
    }

    /** Busca el campo y hace que su mensaje de error desaparezca cuando el usuario lo corrige. */
    private EditText prepararCampo(int idCampo, int idError) {
        final EditText campo = (EditText) findViewById(idCampo);
        final View error = findViewById(idError);
        campo.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int inicio, int cantidad, int despues) {
            }

            @Override
            public void onTextChanged(CharSequence s, int inicio, int antes, int cantidad) {
            }

            @Override
            public void afterTextChanged(Editable texto) {
                marcarError(campo, error, false);
            }
        });
        return campo;
    }

    /** Revisa todos los campos. Si están bien, hace la pregunta de SENESCYT. */
    private void continuar() {
        boolean nombres = revisar(campoNombres, R.id.errorNombres, Validaciones.nombresValidos(texto(campoNombres)));
        boolean cedula = revisar(campoCedula, R.id.errorCedula, Validaciones.cedulaValida(texto(campoCedula)));
        boolean celular = revisar(campoCelular, R.id.errorCelular, Validaciones.celularValido(texto(campoCelular)));
        boolean correo = revisar(campoCorreo, R.id.errorCorreo, Validaciones.correoValido(texto(campoCorreo)));
        boolean ubicacion = revisar(campoUbicacion, R.id.errorUbicacion, Validaciones.ubicacionValida(texto(campoUbicacion)));

        // Lleva al usuario al primer campo con error.
        EditText[] campos = {campoNombres, campoCedula, campoCelular, campoCorreo, campoUbicacion};
        boolean[] correctos = {nombres, cedula, celular, correo, ubicacion};
        for (int i = 0; i < campos.length; i++) {
            if (!correctos[i]) {
                campos[i].requestFocus();
                return;
            }
        }
        Pantalla.ocultarTeclado(this);
        preguntarTitulo();
    }

    private boolean revisar(EditText campo, int idError, boolean valido) {
        marcarError(campo, findViewById(idError), !valido);
        return valido;
    }

    /** Muestra u oculta el mensaje rojo y pinta el borde del campo de rojo. */
    private void marcarError(EditText campo, View error, boolean hayError) {
        error.setVisibility(hayError ? View.VISIBLE : View.GONE);
        campo.setActivated(hayError);
    }

    private void preguntarTitulo() {
        dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.senescyt_titulo)
                .setMessage(R.string.senescyt_pregunta)
                .setCancelable(false)
                .setPositiveButton(R.string.si, (d, boton) -> terminarRegistro(true))
                .setNegativeButton(R.string.no, (d, boton) -> terminarRegistro(false))
                .show();
    }

    private void terminarRegistro(boolean tieneTitulo) {
        Intent intent = new Intent(this, RegistroExitosoActivity.class);
        intent.putExtra(RegistroExitosoActivity.EXTRA_TIENE_TITULO, tieneTitulo);
        startActivity(intent);
        finish();   // Al pulsar Atrás en el mensaje final, se vuelve al inicio y no al formulario.
    }

    private static String texto(EditText campo) {
        return campo.getText().toString();
    }

    @Override
    protected void onDestroy() {
        if (dialogo != null && dialogo.isShowing()) {
            dialogo.dismiss();
        }
        super.onDestroy();
    }
}
