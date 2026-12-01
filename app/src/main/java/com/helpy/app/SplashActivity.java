package com.helpy.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import com.helpy.app.ui.Pantalla;

/** Pantalla de carga: fondo azul con HELPY! durante 2 segundos y luego la pantalla de inicio. */
public class SplashActivity extends Activity {

    private static final long DURACION_MS = 2000;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable abrirInicio = new Runnable() {
        @Override
        @SuppressWarnings("deprecation") // Sigue funcionando en Android 14+; el reemplazo nuevo no existe en Android 7.
        public void run() {
            startActivity(new Intent(SplashActivity.this, InicioActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();   // Así, al pulsar Atrás en el inicio, no se vuelve a la pantalla de carga.
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), null);

        // El logo aparece con una pequeña animación.
        View logo = findViewById(R.id.contenedorLogo);
        logo.setAlpha(0f);
        logo.setScaleX(0.85f);
        logo.setScaleY(0.85f);
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(600).start();

        handler.postDelayed(abrirInicio, DURACION_MS);
    }

    @Override
    protected void onDestroy() {
        // Si el usuario sale antes de los 2 segundos, no se abre la siguiente pantalla.
        handler.removeCallbacks(abrirInicio);
        super.onDestroy();
    }
}
