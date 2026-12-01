package com.helpy.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.helpy.app.datos.ChatRepositorio;
import com.helpy.app.datos.Conversacion;
import com.helpy.app.datos.Repositorio;
import com.helpy.app.logica.Formatos;
import com.helpy.app.modelo.Mensaje;
import com.helpy.app.modelo.Oficio;
import com.helpy.app.modelo.Trabajador;
import com.helpy.app.ui.Avatares;
import com.helpy.app.ui.Pantalla;

/**
 * Chat entre el cliente y el trabajador que acaba de contratar.
 * Las respuestas del trabajador son automáticas (ver ChatSimulado).
 */
public class ChatActivity extends Activity {

    public static final String EXTRA_TRABAJADOR_ID = "com.helpy.app.TRABAJADOR_ID";

    /** Tiempo hasta que aparece "Escribiendo…" y hasta que llega la respuesta. */
    private static final long ESPERA_ESCRIBIENDO_MS = 500;
    private static final long ESPERA_RESPUESTA_MS = 1700;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private Trabajador trabajador;
    private Oficio oficio;
    private Conversacion conversacion;
    private boolean respuestaProgramada;

    private ScrollView scroll;
    private LinearLayout contenedor;
    private EditText campoMensaje;
    private TextView estado;

    private final Runnable mostrarEscribiendo = new Runnable() {
        @Override
        public void run() {
            estado.setText(R.string.chat_escribiendo);
        }
    };

    private final Runnable responder = new Runnable() {
        @Override
        public void run() {
            respuestaProgramada = false;
            Mensaje respuesta = conversacion.responder(trabajador, System.currentTimeMillis());
            if (respuesta != null) {
                mostrar(respuesta);
            }
            estado.setText(getString(R.string.chat_estado, oficio.getNombre()));
            if (conversacion.tieneRespuestaPendiente()) {
                programarRespuesta();
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        trabajador = Repositorio.buscarTrabajador(getIntent().getStringExtra(EXTRA_TRABAJADOR_ID));
        if (trabajador == null) {
            finish();
            return;
        }
        oficio = Repositorio.buscarOficio(trabajador.getOficioId());

        setContentView(R.layout.activity_chat);
        Pantalla.ajustarBordes(findViewById(R.id.raiz), findViewById(R.id.cabecera));
        scroll = (ScrollView) findViewById(R.id.scrollMensajes);
        contenedor = (LinearLayout) findViewById(R.id.contenedorMensajes);
        campoMensaje = (EditText) findViewById(R.id.campoMensaje);
        estado = (TextView) findViewById(R.id.estado);

        // Cuando se abre el teclado, la lista de mensajes se achica: se baja al último mensaje.
        scroll.addOnLayoutChangeListener((v, izquierda, arriba, derecha, abajo,
                antesIzquierda, antesArriba, antesDerecha, antesAbajo) -> {
            if (abajo < antesAbajo) {
                scroll.post(() -> scroll.scrollTo(0, contenedor.getHeight()));
            }
        });

        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());
        findViewById(R.id.botonEnviar).setOnClickListener(v -> enviar());
        Avatares.mostrar((TextView) findViewById(R.id.avatar), trabajador);
        ((TextView) findViewById(R.id.nombreTrabajador)).setText(trabajador.getNombre());
        estado.setText(getString(R.string.chat_estado, oficio.getNombre()));

        // La conversación se guarda en memoria: si giras el celular o vuelves a contratar
        // a la misma persona, aparecen los mensajes anteriores.
        conversacion = ChatRepositorio.conversacionCon(trabajador.getId());
        if (conversacion.estaVacia()) {
            conversacion.agregarAviso(getString(R.string.chat_inicio, trabajador.getNombre(),
                    oficio.getNombre(), trabajador.getPrecioPorHora()), System.currentTimeMillis());
        }
        for (Mensaje mensaje : conversacion.getMensajes()) {
            mostrar(mensaje);
        }
        if (conversacion.tieneRespuestaPendiente()) {
            programarRespuesta();
        }
    }

    /** Envía lo que escribió el cliente y programa la respuesta del trabajador. */
    private void enviar() {
        String texto = campoMensaje.getText().toString().trim();
        if (texto.isEmpty()) {
            return;
        }
        campoMensaje.setText("");
        mostrar(conversacion.agregarEnviado(texto, System.currentTimeMillis()));
        programarRespuesta();
    }

    private void programarRespuesta() {
        if (respuestaProgramada) {
            return;
        }
        respuestaProgramada = true;
        handler.postDelayed(mostrarEscribiendo, ESPERA_ESCRIBIENDO_MS);
        handler.postDelayed(responder, ESPERA_RESPUESTA_MS);
    }

    /** Dibuja un mensaje en la pantalla según quién lo escribió. */
    private void mostrar(Mensaje mensaje) {
        int diseno;
        if (mensaje.getTipo() == Mensaje.Tipo.ENVIADO) {
            diseno = R.layout.item_mensaje_enviado;
        } else if (mensaje.getTipo() == Mensaje.Tipo.RECIBIDO) {
            diseno = R.layout.item_mensaje_recibido;
        } else {
            diseno = R.layout.item_mensaje_sistema;
        }
        View vista = getLayoutInflater().inflate(diseno, contenedor, false);
        ((TextView) vista.findViewById(R.id.texto)).setText(mensaje.getTexto());
        TextView hora = (TextView) vista.findViewById(R.id.hora);
        if (hora != null) {
            hora.setText(Formatos.hora(mensaje.getHora()));
        }
        contenedor.addView(vista);
        scroll.post(() -> scroll.smoothScrollTo(0, contenedor.getHeight()));
    }

    @Override
    protected void onDestroy() {
        // Las respuestas pendientes se vuelven a programar al abrir de nuevo el chat.
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
