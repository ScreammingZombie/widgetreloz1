# Clock Widget - Reloj 24h Minimalista

Widget de reloj para Android: formato 24h, fecha pequeña abajo, centrado, ocupa 1 celda vertical y se redimensiona solo horizontalmente.

## Características
- **Hora 24h** (HH:mm) grande y centrada
- **Fecha corta** (dd MMM, ej. "15 ene") pequeña debajo
- **Centrado horizontal** automático al redimensionar
- **1 celda vertical fija** (altura mínima 40dp)
- **Actualización exacta al minuto** (servicio background)
- **Sin permisos extra** ni batería extra

## Compilar localmente

```bash
# Requisitos: JDK 17+, Android SDK (API 34), ANDROID_HOME configurado
./gradlew assembleDebug
# APK en: app/build/outputs/apk/debug/app-debug.apk
```

## Compilar en GitHub Actions (recomendado)

1. **Sube este repo a GitHub**
2. **Actions → Build Clock Widget APK → Run workflow** (o empuja a main)
3. **Artifacts** → descarga `clock-widget-debug-apk` (app-debug.apk)
4. **Releases** → al crear tag `v1.0.0` se publica release con APKs

### Crear release firmado (opcional)
Para APK firmado en releases, añade en **Settings → Secrets → Actions**:
- `KEYSTORE_BASE64` (keystore en base64)
- `KEYSTORE_PASSWORD`
- `KEY_ALIAS`
- `KEY_PASSWORD`

Y descomenta la sección de signing en `app/build.gradle.kts` + step de signing en workflow.

## Instalar en el móvil
1. Descarga `app-debug.apk` (de Actions o build local)
2. Transfiere al móvil (cable, Telegram, Drive, etc.)
3. Abre el APK → **Instalar** (permite orígenes desconocidos si pide)
4. Home → mantén pulsado → **Widgets** → **Reloj 24h** → arrastra
5. Redimensiona: solo bordes laterales (horizontal)

## Estructura
```
app/src/main/
├── AndroidManifest.xml
├── java/com/example/clockwidget/
│   ├── ClockWidgetProvider.kt      # Widget + RemoteViews
│   ├── ClockUpdateService.kt       # Actualización cada minuto exacto
│   └── ClockWidgetConfigureActivity.kt
├── res/
│   ├── layout/clock_widget_layout.xml
│   ├── values/strings.xml
│   └── xml/clock_widget_info.xml   # 1 celda vertical, resize horizontal
```

## Licencia
MIT — úsalo libremente.