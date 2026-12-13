# Errores cometidos y lecciones - Biblioteca Lucas

Registro honesto para no repetirlos en otras apps. Fecha: 2026-12-13.

## 1. Causa raiz del cierre (v2.0-v2.2): ArrayAdapter sin fieldId

```java
// MAL: simple_list_item_2 es TwoLineListItem, no un TextView
new ArrayAdapter<>(this, android.R.layout.simple_list_item_2, visibles);
// BIEN: decir en que campo escribir
new ArrayAdapter<>(this, android.R.layout.simple_list_item_2, android.R.id.text1, visibles);
```

Sintoma: la app abria un instante, cargaba los 115 libros y Android mostraba "Biblioteca Lucas continua fallando". Reventaba al dibujar la primera fila con `IllegalStateException`. No era la red, ni los assets, ni los hilos.

Leccion: cuando una app abre y muere al mostrar datos, sospechar primero del render de la lista (adaptador, layouts, ids), no de la carga de datos.

## 2. Se entregaron 3 versiones sin ejecutar la app

v2.0, v2.1 y v2.2 se verificaron en papel (firma, dex, JSON, badging) pero nunca se abrieron en emulador ni en aparato. Compilar no es funcionar.

Regla: ninguna APK se entrega sin abrirla al menos una vez (emulador o celular) y recorrer la pantalla principal. Si no hay emulador, decirlo y pedir la prueba como parte de la entrega, no como sorpresa.

## 3. Se arreglo lo que no era (hilos, lambdas, iconos)

v2.1 ataco iconos y pantalla de error; v2.2 ataco hilos y lambdas. Mejoras reales, pero ninguna era la causa. Sin reproducir el fallo, cada arreglo es una adivinanza.

Regla: reproducir primero, diagnosticar con evidencia (stacktrace, codigo, log), arreglar despues. Una pantalla de error con stacktrace desde la v1 habria ahorrado dos versiones.

## 4. Clave de firma en texto plano en build.sh

El script de compilacion llevaba la contrasena del keystore escrita. Aunque el repo era local, eso quema la clave si el script se comparte.

Regla: claves solo por entorno o almacen seguro; `*.jks`, `*.keystore` y `.env` en `.gitignore`; escanear antes de publicar; rotar la clave si alguna vez salio del entorno controlado.

## 5. Foto de cola privada dentro del APK/repo

`assets/cola.json` contenia descripciones y checkpoints internos. En un repo publico eso expone trabajo interno.

Regla: separar dato publico (catalogo) de dato interno (cola). En el repo va un ejemplo sanitizado; la foto real se genera localmente y no se versiona.

## 6. Otros hallazgos de la auditoria (menores, a corregir en v2.4)

- El `UncaughtExceptionHandler` muestra el error pero no termina el proceso: riesgo de app zombi. Debe mostrar y cerrar limpio.
- Enlaces remotos (`enlace_zenodo`) sin validar esquema: solo abrir `https://`.
- Descarga HTTP sin limite de tamano: riesgo de memoria si el servidor devuelve algo enorme. Poner tope y timeouts (ya habia 5 s / 5 s).
- `allowBackup=true` innecesario para esta app.
- Buscador O(n) con `toString` por tecla: suficiente para 115 libros, no para miles.

## Checklist antes de entregar cualquier app

1. Abrir la app (emulador o celular) y recorrer cada pestana.
2. Probar sin conexion y con conexion.
3. Lista con datos reales: primera fila, ultima fila, busqueda vacia y sin resultados.
4. `versionCode` mayor que el instalado; misma firma para actualizar encima.
5. `apksigner verify`, `zipalign -c`, `aapt2 dump badging`, sha256.
6. Escaneo de secretos y datos privados en todo lo que se publica.
7. Pantalla de error con stacktrace, nunca cierre silencioso.
