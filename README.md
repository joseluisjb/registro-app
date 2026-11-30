# RegistroApp

Aplicación Android para el registro de usuarios. Consume el backend REST desarrollado en Spring Boot.

## Requisitos previos

- Android Studio instalado
- Backend corriendo localmente — repositorio: https://github.com/joseluisjb/registro-backend.git

## Configuración del backend

Clona y ejecuta el backend antes de correr la app:

```bash
git clone https://github.com/joseluisjb/registro-backend.git
cd registro-backend
```

Crea el archivo `src/main/resources/application.properties` a partir del ejemplo incluido y configura tus credenciales de base de datos. Luego ejecuta el proyecto con Maven o desde tu IDE.

## Solución de error de red en dispositivo físico

Si pruebas en un **dispositivo físico** (no emulador), ejecuta estos comandos para redirigir el tráfico de la app hacia el backend en tu PC:

```bash
cd C:\Users\jljb1\AppData\Local\Android\Sdk\platform-tools
adb.exe reverse tcp:8080 tcp:8080
```

> En el **emulador de Android Studio** no es necesario.

## Abrir en Android Studio

1. Abre Android Studio
2. Selecciona **File > Open**
3. Navega a la carpeta del proyecto y selecciónala
4. Espera a que Gradle sincronice las dependencias
5. Asegúrate de tener el backend corriendo en el puerto 8080
6. Presiona **Run** o `Shift + F10`
