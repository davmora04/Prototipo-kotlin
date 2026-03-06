# Guía de Configuración Inicial

## Requisitos previos

- Android Studio Hedgehog (2023.1.1) o superior
- JDK 17 o superior
- SDK de Android con API 34 instalado

## Pasos para configurar el proyecto

### 1. Abrir en Android Studio

1. Abre Android Studio
2. Selecciona "Open" o "File > Open"
3. Navega a la carpeta `Prototipo-kotlin` y ábrela

### 2. Configurar Gradle Wrapper (si es necesario)

Si Android Studio no configura automáticamente el Gradle Wrapper, ejecuta en la terminal:

```bash
# En Windows PowerShell (dentro de la carpeta del proyecto)
gradle wrapper --gradle-version 8.2
```

O deja que Android Studio lo configure automáticamente cuando abras el proyecto.

### 3. Sincronizar Gradle

- Android Studio debería mostrar un banner "Gradle sync needed"
- Haz clic en "Sync Now"
- Espera a que se descarguen todas las dependencias

### 4. Configurar el SDK de Android

Si Android Studio pide configurar el SDK:
1. Ve a File > Settings > Appearance & Behavior > System Settings > Android SDK
2. Asegúrate de tener instalado:
   - Android SDK Platform 34
   - Android SDK Build-Tools
   - Android SDK Platform-Tools

### 5. Ejecutar la aplicación

1. Crea un emulador Android o conecta un dispositivo físico
2. Haz clic en el botón "Run" (▶) en la barra de herramientas
3. Selecciona tu dispositivo/emulador
4. ¡La aplicación debería compilar y ejecutarse!

## Solución de problemas

### Error: "SDK location not found"

Crea un archivo `local.properties` en la raíz del proyecto con:
```
sdk.dir=C\:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk
```
(Ajusta la ruta según tu instalación de Android SDK)

### Error de compilación de Gradle

- Asegúrate de tener conexión a internet para descargar dependencias
- Verifica que estás usando JDK 17
- Intenta con "File > Invalidate Caches / Restart"

### La app no compila

- Verifica que todas las dependencias se hayan descargado correctamente
- Revisa la consola de Gradle para mensajes de error específicos
- Asegúrate de tener el Android SDK 34 instalado

## Estructura de pantallas para probar

1. **Login** → Pantalla inicial
2. Haz clic en "Login" para ir al **Home**
3. Desde Home puedes:
   - Ver lista de restaurantes
   - Filtrar por categoría (chips en la parte superior)
   - Hacer clic en un restaurante para ver detalles
   - Usar el ícono de búsqueda (arriba a la derecha)
   - Acceder al perfil (ícono de persona)
4. En la barra de navegación inferior:
   - **Home**: Lista de restaurantes
   - **Map**: Vista de mapa (placeholder)
   - **Search**: Búsqueda de restaurantes
   - **Favorites**: Restaurantes favoritos

## Características implementadas

✅ 12 pantallas completas con Material Design 3
✅ Sistema de navegación funcional
✅ Filtros de búsqueda
✅ Diseño responsivo
✅ Datos de ejemplo incluidos
✅ Tema personalizado con colores de la marca

## Notas importantes

- Este es un **prototipo funcional** con datos mock
- Las imágenes usan placeholders (iniciales del restaurante)
- No hay conexión a backend real
- El sistema de autenticación es simulado (cualquier email/password funciona)

¡Disfruta explorando la aplicación! 🎉
