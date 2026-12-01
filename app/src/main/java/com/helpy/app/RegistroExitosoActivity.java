package com.helpy.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.helpy.app.ui.Pantalla;

/** Mensaje final del registro. Cambia según si el prestador tiene o no un título SENESCYT. */
public class RegistroExitosoActivity extends Activity {

    public static final String EXTRA_TIENE_TITULO = "com.helpy.app.TIENE_TITULO";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_exitoso);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), null);

        boolean tieneTitulo = getIntent().getBooleanExtra(EXTRA_TIENE_TITULO, false);
        ((TextView) findViewById(R.id.mensaje)).setText(tieneTitulo
                ? R.string.registro_mensaje_con_titulo   // verificación en 2 días hábiles
                : R.string.registro_mensaje_sin_titulo); // un asesor lo contacta, 4 días hábiles

        findViewById(R.id.botonVolver).setOnClickListener(v -> {
            Intent intent = new Intent(this, InicioActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}
