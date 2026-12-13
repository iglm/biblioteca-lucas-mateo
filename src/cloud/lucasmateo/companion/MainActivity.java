package cloud.lucasmateo.companion;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Biblioteca Lucas Mateo v2.3 (versionCode 5) - Lucas Mateo Tabares Franco.
 *
 * Metodo de ingenieria aplicado:
 * - Cero red / assets / parseo grande en el hilo UI: todo va en ExecutorService.
 * - UI solo se toca en hilo principal (runOnUiThread / Handler main).
 * - try/catch en assets, HTTP (timeouts 5s/5s) y JSON, con fallback seguro.
 * - UncaughtExceptionHandler global: pantalla de error con stacktrace, nunca
 *   cierre silencioso.
 * - Sin lambdas ni invokedynamic: clases anonimas Java 8, dex compatible API 26+.
 */
public class MainActivity extends Activity {
    private static final String CATALOGO_URL =
        "https://raw.githubusercontent.com/iglm/lucas-mateo-books-catalog/main/catalog.json";
    private static final String VERDE = "#1B5E20";
    private static final String VERDE_CLARO = "#E8F5E9";

    private final ExecutorService fondo = Executors.newSingleThreadExecutor();
    private final List<JSONObject> libros = new ArrayList<JSONObject>();
    private final List<JSONObject> misiones = new ArrayList<JSONObject>();
    private final List<JSONObject> visibles = new ArrayList<JSONObject>();

    private boolean modoLibros = true;
    private String origen = "Cargando catalogo guardado...";
    private String corte = "2026-12-10";
    private String fotoCola = "sin fecha";
    private boolean destruida = false;

    private TextView resumen;
    private EditText buscador;
    private Button btnLibros;
    private Button btnCola;
    private ArrayAdapter<JSONObject> adapter;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        instalarManejadorGlobal();
        try {
            construirInterfaz();
            cargarTodoEnFondo();
        } catch (Throwable t) {
            mostrarError(t);
        }
    }

    @Override protected void onDestroy() {
        destruida = true;
        try { fondo.shutdownNow(); } catch (Throwable ignored) {}
        super.onDestroy();
    }

    private void instalarManejadorGlobal() {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            public void uncaughtException(Thread hilo, final Throwable e) {
                try {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() { mostrarError(e); }
                    });
                } catch (Throwable ignored) {}
            }
        });
    }

    private void mostrarError(Throwable t) {
        try {
            TextView error = new TextView(this);
            error.setPadding(48, 64, 48, 48);
            error.setTextSize(15);
            error.setTextColor(Color.rgb(120, 20, 20));
            error.setText("Biblioteca Lucas Mateo no pudo iniciar.\n\nError: " + t
                + "\n\n" + android.util.Log.getStackTraceString(t)
                + "\n\nHaz captura de esta pantalla y enviala para corregirla.");
            setContentView(error);
        } catch (Throwable ignored) {}
    }

    // ---------- Interfaz (solo hilo UI, sin IO) ----------
    private void construirInterfaz() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(250, 250, 250));

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setPadding(40, 44, 40, 28);
        header.setBackgroundColor(Color.parseColor(VERDE));
        TextView titulo = new TextView(this);
        titulo.setText("Biblioteca Lucas Mateo");
        titulo.setTextColor(Color.WHITE);
        titulo.setTextSize(26);
        titulo.setTypeface(Typeface.DEFAULT_BOLD);
        header.addView(titulo);
        TextView sub = new TextView(this);
        sub.setText("Lucas Mateo Tabares Franco \u2022 Versi\u00f3n 2.3");
        sub.setTextColor(Color.rgb(220, 240, 225));
        sub.setTextSize(14);
        header.addView(sub);
        root.addView(header);

        resumen = new TextView(this);
        resumen.setPadding(40, 20, 40, 20);
        resumen.setTextSize(15);
        resumen.setTextColor(Color.parseColor(VERDE));
        resumen.setBackgroundColor(Color.parseColor(VERDE_CLARO));
        root.addView(resumen);

        LinearLayout fila = new LinearLayout(this);
        fila.setOrientation(LinearLayout.HORIZONTAL);
        fila.setPadding(28, 10, 28, 4);
        btnLibros = boton("Biblioteca");
        btnCola = boton("Cola");
        fila.addView(btnLibros, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        fila.addView(btnCola, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        root.addView(fila);
        btnLibros.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { modoLibros = true; refrescar(); }
        });
        btnCola.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { modoLibros = false; refrescar(); }
        });

        buscador = new EditText(this);
        buscador.setHint("Buscar t\u00edtulo, tema, DOI o misi\u00f3n...");
        buscador.setSingleLine(true);
        buscador.setPadding(36, 24, 36, 24);
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        bp.setMargins(28, 8, 28, 8);
        root.addView(buscador, bp);
        buscador.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int d) {}
            public void onTextChanged(CharSequence s, int a, int c, int d) { refrescar(); }
            public void afterTextChanged(Editable s) {}
        });

        ListView lista = new ListView(this);
        lista.setDividerHeight(2);
        // CAUSA RAIZ v2.0-v2.2: sin fieldId, ArrayAdapter exige que el recurso
        // sea un TextView; simple_list_item_2 es TwoLineListItem y lanzaba
        // IllegalStateException al renderizar la primera fila cargada.
        adapter = new ArrayAdapter<JSONObject>(this, android.R.layout.simple_list_item_2,
                android.R.id.text1, visibles) {
            @Override public View getView(int pos, View convert, ViewGroup parent) {
              try {
                View v = super.getView(pos, convert, parent);
                TextView t1 = (TextView) v.findViewById(android.R.id.text1);
                TextView t2 = (TextView) v.findViewById(android.R.id.text2);
                JSONObject o = (pos >= 0 && pos < visibles.size()) ? visibles.get(pos) : new JSONObject();
                t1.setTextSize(16);
                t1.setTypeface(Typeface.DEFAULT_BOLD);
                t1.setTextColor(Color.rgb(30, 40, 30));
                t2.setTextSize(13);
                t2.setTextColor(Color.rgb(100, 95, 80));
                if (modoLibros) {
                    t1.setText(o.optString("titulo", "Sin titulo"));
                    String extra = "Tema: " + o.optString("tema", o.optString("grupo", ""));
                    if (o.optInt("paginas") > 0) extra += " | " + o.optInt("paginas") + " p\u00e1gs.";
                    if (!o.optString("doi").isEmpty()) extra += "\nDOI: " + o.optString("doi") + "\n[ Abrir en Zenodo ]";
                    t2.setText(extra);
                } else {
                    t1.setText(o.optString("id") + " \u00b7 " + o.optString("descripcion"));
                    String extra = estadoBonito(o.optString("estado")) + " \u00b7 tama\u00f1o " + o.optString("tamano");
                    if (!o.optString("checkpoint").isEmpty()) extra += "\n" + o.optString("checkpoint");
                    t2.setText(extra);
                }
                v.setPadding(28, 14, 28, 14);
                return v;
              } catch (Throwable t) {
                TextView seguro = new TextView(MainActivity.this);
                seguro.setPadding(28, 20, 28, 20);
                seguro.setText("Fila no disponible");
                return seguro;
              }
            }
        };
        lista.setAdapter(adapter);
        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> p, View v, int pos, long id) {
                if (pos >= 0 && pos < visibles.size()) detalle(visibles.get(pos));
            }
        });
        root.addView(lista, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));

        LinearLayout fila2 = new LinearLayout(this);
        fila2.setOrientation(LinearLayout.HORIZONTAL);
        fila2.setPadding(28, 8, 28, 24);
        Button recargar = boton("\u21bb Recargar cat\u00e1logo");
        recargar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { cargarVivoEnFondo(); }
        });
        Button web = boton("lucasmateo.cloud");
        web.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { abrir("https://lucasmateo.cloud"); }
        });
        fila2.addView(recargar, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        fila2.addView(web, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        root.addView(fila2);

        setContentView(root);
        refrescar();
    }

    private Button boton(String t) {
        Button b = new Button(this);
        b.setText(t);
        b.setAllCaps(false);
        b.setTextSize(16);
        return b;
    }

    private String estadoBonito(String e) {
        if ("completada".equals(e)) return "\u2714 Completada";
        if ("en_progreso".equals(e)) return "\u25cf En progreso";
        if ("bloqueada".equals(e)) return "\u26d4 Bloqueada";
        if ("pausada".equals(e)) return "\u23f8 Pausada";
        return "\u25cb Pendiente";
    }

    // ---------- Trabajo pesado: SOLO en ExecutorService ----------
    private void cargarTodoEnFondo() {
        fondo.execute(new Runnable() {
            public void run() {
                // 1) Fallback embebido inmediato (assets en fondo).
                final List<JSONObject> librosLocal = new ArrayList<JSONObject>();
                final List<JSONObject> misionesLocal = new ArrayList<JSONObject>();
                String corteLocal = corte;
                String fotoLocal = fotoCola;
                try {
                    JSONObject datos = new JSONObject(leerAsset("catalog.json"));
                    corteLocal = datos.optString("fecha_de_corte", corteLocal);
                    llenar(librosLocal, datos.optJSONArray("libros"));
                } catch (Throwable ignored) { /* fallback vacio, nunca crash */ }
                try {
                    JSONObject datos = new JSONObject(leerAsset("cola.json"));
                    fotoLocal = datos.optString("generado", fotoLocal);
                    llenar(misionesLocal, datos.optJSONArray("misiones"));
                } catch (Throwable ignored) { /* fallback vacio, nunca crash */ }
                final String corteF = corteLocal;
                final String fotoF = fotoLocal;
                publicar(new Runnable() {
                    public void run() {
                        libros.clear(); libros.addAll(librosLocal);
                        misiones.clear(); misiones.addAll(misionesLocal);
                        corte = corteF; fotoCola = fotoF;
                        origen = libros.isEmpty()
                            ? "Sin cat\u00e1logo guardado"
                            : "Sin conexi\u00f3n, usando cat\u00e1logo guardado";
                        refrescar();
                    }
                });
                // 2) Catalogo en vivo (red en fondo).
                descargarCatalogo();
            }
        });
    }

    private void cargarVivoEnFondo() {
        origen = "Actualizando cat\u00e1logo desde GitHub...";
        refrescar();
        fondo.execute(new Runnable() {
            public void run() { descargarCatalogo(); }
        });
    }

    /** Solo llamar desde hilo de fondo. */
    private void descargarCatalogo() {
        HttpURLConnection c = null;
        try {
            c = (HttpURLConnection) new URL(CATALOGO_URL).openConnection();
            c.setConnectTimeout(5000);
            c.setReadTimeout(5000);
            c.setRequestProperty("User-Agent", "BibliotecaLucasMateo/2.3 Android");
            int code = c.getResponseCode();
            if (code != 200) throw new Exception("HTTP " + code);
            String texto = leerTodo(c.getInputStream());
            JSONObject datos = new JSONObject(texto);
            final List<JSONObject> nuevos = new ArrayList<JSONObject>();
            llenar(nuevos, datos.optJSONArray("libros"));
            if (nuevos.isEmpty()) throw new Exception("catalogo vacio");
            final String corteNuevo = datos.optString("fecha_de_corte", corte);
            publicar(new Runnable() {
                public void run() {
                    libros.clear(); libros.addAll(nuevos);
                    corte = corteNuevo;
                    origen = "\u2714 Cat\u00e1logo EN VIVO";
                    refrescar();
                }
            });
        } catch (final Throwable e) {
            publicar(new Runnable() {
                public void run() {
                    origen = "Sin conexi\u00f3n, usando cat\u00e1logo guardado";
                    refrescar();
                }
            });
        } finally {
            if (c != null) try { c.disconnect(); } catch (Throwable ignored) {}
        }
    }

    private void llenar(List<JSONObject> destino, JSONArray arr) {
        if (arr == null) return;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null) destino.add(o);
        }
    }

    private String leerAsset(String nombre) throws Exception {
        InputStream in = getAssets().open(nombre);
        try { return leerTodo(in); } finally { try { in.close(); } catch (Throwable ignored) {} }
    }

    private String leerTodo(InputStream in) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
        return new String(out.toByteArray(), "UTF-8");
    }

    private void publicar(final Runnable r) {
        if (destruida) return;
        runOnUiThread(new Runnable() {
            public void run() { if (!destruida) r.run(); }
        });
    }

    // ---------- UI: refresco y detalle (solo hilo principal) ----------
    private void refrescar() {
        if (resumen == null || adapter == null || btnLibros == null || btnCola == null) return;
        String q = buscador == null ? "" : buscador.getText().toString().trim().toLowerCase(Locale.ROOT);
        visibles.clear();
        List<JSONObject> fuente = modoLibros ? libros : misiones;
        for (JSONObject o : fuente) {
            if (q.isEmpty() || o.toString().toLowerCase(Locale.ROOT).contains(q)) visibles.add(o);
        }
        btnLibros.setText("Biblioteca (" + libros.size() + ")");
        btnCola.setText("Cola (" + misiones.size() + ")");
        if (modoLibros) {
            resumen.setText(origen + " \u2022 " + libros.size() + " libros \u2022 Corte: "
                + corte + " \u2022 Mostrando: " + visibles.size());
        } else {
            int comp = 0, bloq = 0, prog = 0;
            for (JSONObject o : misiones) {
                String e = o.optString("estado");
                if ("completada".equals(e)) comp++;
                else if ("bloqueada".equals(e)) bloq++;
                else if ("en_progreso".equals(e)) prog++;
            }
            resumen.setText("Foto de cola " + fotoCola + ": " + comp + " completadas \u2022 "
                + prog + " en progreso \u2022 " + bloq + " bloqueadas \u2022 Mostrando: " + visibles.size());
        }
        adapter.notifyDataSetChanged();
    }

    private void detalle(JSONObject o) {
        try {
            AlertDialog.Builder d = new AlertDialog.Builder(this);
            if (modoLibros) {
                d.setTitle(o.optString("titulo", "Libro"));
                StringBuilder msg = new StringBuilder();
                msg.append("Tema: ").append(o.optString("tema", o.optString("grupo", "")));
                if (o.optInt("paginas") > 0) msg.append("\nP\u00e1ginas: ").append(o.optInt("paginas"));
                JSONArray au = o.optJSONArray("autores");
                if (au != null && au.length() > 0) {
                    msg.append("\n\nAutores: ");
                    for (int i = 0; i < au.length(); i++) {
                        if (i > 0) msg.append(", ");
                        msg.append(au.optString(i));
                    }
                }
                if (!o.optString("doi").isEmpty()) msg.append("\n\nDOI: ").append(o.optString("doi"));
                if (!o.optString("estado").isEmpty()) msg.append("\nEstado: ").append(o.optString("estado"));
                d.setMessage(msg.toString());
                String enlace = o.optString("enlace_zenodo");
                if (enlace.isEmpty() && !o.optString("doi").isEmpty())
                    enlace = "https://doi.org/" + o.optString("doi");
                if (!enlace.isEmpty()) {
                    final String u = enlace;
                    d.setPositiveButton("Abrir en Zenodo", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface di, int w) { abrir(u); }
                    });
                }
                d.setNegativeButton("Cerrar", null);
            } else {
                d.setTitle(o.optString("id") + " \u00b7 " + estadoBonito(o.optString("estado")));
                String msg = o.optString("descripcion") + "\n\nTama\u00f1o: " + o.optString("tamano");
                if (!o.optString("checkpoint").isEmpty()) msg += "\n\nEvidencia: " + o.optString("checkpoint");
                d.setMessage(msg);
                d.setPositiveButton("Cerrar", null);
            }
            d.show();
        } catch (Throwable t) {
            Toast.makeText(this, "No se pudo abrir la ficha: " + t.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void abrir(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Throwable t) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_LONG).show();
        }
    }
}
