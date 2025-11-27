#!/usr/bin/env bash

# ==========================================
# CONFIGURACIÓN DEL PROYECTO QUELEDOY
# ==========================================

echo "🚀 Iniciando configuración del proyecto QueLeCompro..."

# 1. CREAR KEYSTORE
echo "📌 Paso 1: Crear Keystore para firma del APK..."
read -p "¿Deseas crear un nuevo keystore? (s/n): " crear_ks

if [ "$crear_ks" == "s" ]; then
    keytool -genkey -v -keystore release.jks \
      -keyalg RSA -keysize 2048 -validity 10000 \
      -alias queledoy_key
    echo "✅ Keystore creado: release.jks"
fi

# 2. VERIFICAR BACKEND
echo ""
echo "📌 Paso 2: Configurar Backend..."
echo "⚠️  Asegúrate que el backend esté corriendo en:"
echo "   http://localhost:8080"
read -p "¿Backend listo? (s/n): " backend_ok

if [ "$backend_ok" == "s" ]; then
    echo "✅ Backend verificado"
    # Cambiar URL en RetrofitInstance.kt si es necesario
    echo "💡 Si ejecutas en dispositivo físico, cambia la URL en:"
    echo "   RetrofitInstance.kt"
    echo "   De: 'http://10.0.2.2:8080/'"
    echo "   A: 'http://[IP_SERVIDOR]:8080/'"
fi

# 3. COMPILAR APK
echo ""
echo "📌 Paso 3: Compilar APK..."
read -p "¿Deseas compilar el APK firmado? (s/n): " compilar

if [ "$compilar" == "s" ]; then
    chmod +x gradlew
    ./gradlew assembleRelease
    echo "✅ APK compilado en: app/build/outputs/apk/release/"
fi

# 4. EJECUTAR TESTS
echo ""
echo "📌 Paso 4: Tests unitarios..."
read -p "¿Deseas ejecutar los tests? (s/n): " tests

if [ "$tests" == "s" ]; then
    ./gradlew test
    echo "✅ Tests completados"
fi

echo ""
echo "🎉 ¡Configuración completada!"
echo ""
echo "📋 Próximos pasos:"
echo "1. Abre el proyecto en Android Studio"
echo "2. Sincroniza Gradle"
echo "3. Ejecuta la aplicación en el emulador/dispositivo"
