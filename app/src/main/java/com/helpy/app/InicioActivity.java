package com.helpy.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.helpy.app.ui.Pantalla;

/** Pantalla de inicio con las dos opciones: Necesito Ayuda y Ofrezco Ayuda. */
public class InicioActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), findViewById(R.id.cabecera));

        findViewById(R.id.opcionNecesito).setOnClickListener(
                v -> startActivity(new Intent(this, BuscarOficioActivity.class)));

        findViewById(R.id.opcionOfrezco).setOnClickListener(
                v -> startActivity(new Intent(this, RegistroActivity.class)));
    }
}
