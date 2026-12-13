#!/bin/bash
# Biblioteca Lucas Mateo - compilacion manual sin Gradle
# Requiere: JDK 17, Android SDK build-tools 35 y platform android-35.
# Firma: NUNCA escribas la clave aqui. Pasala por entorno:
#   export ANDROID_SDK=$HOME/Android/Sdk
#   export KEYSTORE=$HOME/.android/lucas-companion.jks
#   export KS_PASS='...' KEY_PASS='...'
#   ./build.sh
set -euo pipefail
BASE="$(cd "$(dirname "$0")" && pwd)"
: "${ANDROID_SDK:?Define ANDROID_SDK}"
: "${KEYSTORE:?Define KEYSTORE (ruta al .jks, fuera del repo)}"
: "${KS_PASS:?Define KS_PASS por entorno, nunca en el script}"
: "${KEY_PASS:=$KS_PASS}"
BT="$ANDROID_SDK/build-tools/35.0.0"
AJAR="$ANDROID_SDK/platforms/android-35/android.jar"
OUT="$BASE/build"; APK="${1:-$BASE/biblioteca-lucas.apk}"
rm -rf "$OUT"; mkdir -p "$OUT/classes" "$OUT/dex"
"$BT/aapt2" compile --dir "$BASE/res" -o "$OUT/res.zip"
"$BT/aapt2" link -o "$OUT/base.apk" -I "$AJAR" --manifest "$BASE/AndroidManifest.xml" -A "$BASE/assets" "$OUT/res.zip"
javac -encoding UTF-8 -source 8 -target 8 -cp "$AJAR" -d "$OUT/classes" "$BASE/src/cloud/lucasmateo/companion/MainActivity.java"
"$BT/d8" --min-api 26 --lib "$AJAR" --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')
(cd "$OUT/dex" && python3 -c "import zipfile,sys; z=zipfile.ZipFile(sys.argv[1],'a'); z.write('classes.dex'); z.close()" "$OUT/base.apk")
"$BT/zipalign" -f 4 "$OUT/base.apk" "$OUT/aligned.apk"
"$BT/apksigner" sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KEY_PASS" --out "$APK" "$OUT/aligned.apk"
"$BT/apksigner" verify --verbose "$APK"
"$BT/aapt2" dump badging "$APK"
sha256sum "$APK"
