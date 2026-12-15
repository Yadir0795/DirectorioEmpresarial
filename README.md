# Directorio Empresarial

Aplicación de escritorio educativa para centralizar información de empresas y contactos. Mantiene una interfaz construida con Java Swing y permite registrar, consultar, editar y eliminar empresas. Algunos datos se muestran en pantalla y pueden copiarse para facilitar el trabajo.

El proyecto nació para sustituir información repartida entre varios archivos Excel. La aplicación asume por ahora el uso local por una sola persona a la vez.

## Funciones

- Formularios Swing para crear, consultar y editar empresas.
- Validaciones de campos y controles visuales personalizados.
- Copia de datos seleccionados al portapapeles.
- Persistencia local mediante SQLite.
- Importación inicial del archivo binario legado `datosEmpresas.bin`, cuando está presente en el directorio de trabajo. El archivo legado se conserva.

## Tecnologías

- Java 11 como versión mínima de compilación (`--release 11`).
- Swing para la interfaz gráfica.
- Maven para dependencias, compilación y pruebas.
- SQLite mediante JDBC para almacenamiento local.
- JUnit Jupiter para pruebas automatizadas.

## Estructura

```text
src/main/java/       Código Java de la aplicación
src/main/resources/  Imágenes de la interfaz
src/test/java/       Pruebas automatizadas
```

Los formularios `.form` de Swing se mantienen junto a sus clases de pantalla como referencia editable.

## Compilar y verificar

Se requiere un JDK 11 o posterior y Maven 3.9 o posterior.

```bash
mvn verify
```

Para abrir la aplicación desde un IDE, importa el proyecto como proyecto Maven y ejecuta `main.LibroDeContactos`. Si la consola muestra el aviso de acceso nativo de SQLite, agrega `--enable-native-access=ALL-UNNAMED` en las opciones de la JVM de la configuración de ejecución. El JAR generado por `mvn package` no es autónomo; para distribuir la aplicación se utiliza el instalador de Windows descrito a continuación.

## Instalador de Windows

El flujo **Windows installer** de GitHub Actions genera un instalador `.exe` para Windows x64. Incluye un runtime de Java, agrega accesos directos al escritorio y al menú Inicio, permite elegir la carpeta de instalación y habilita el acceso nativo que usa SQLite. No requiere Java ni un servidor SQLite instalado en el equipo de destino.

El flujo se ejecuta al actualizar código o `pom.xml` en `codex/modernizacion`. El instalador se publica como artefacto temporal de GitHub Actions por 14 días; no se crea una versión pública automáticamente. Para descargarlo, abre la ejecución de **Windows installer** correspondiente al commit y descarga el artefacto `DirectorioEmpresarial-Windows` desde la sección **Artifacts**.

Antes de aceptar una versión candidata en Windows, instala el `.exe`, confirma los accesos directos, inicia la aplicación y revisa que se carguen los datos. Crea, edita y elimina un registro de prueba, cierra y vuelve a abrir la aplicación para comprobar la persistencia. Al probar una actualización, confirma que los registros anteriores se conserven y que exista una copia en `~/.directorio-empresarial/respaldos/`. Verifica la desinstalación desde Windows y confirma que los datos sigan en el perfil del usuario. Estas comprobaciones en un equipo real siguen pendientes aunque la compilación y las pruebas automatizadas pasen.

## Ubicación de datos

La base local se guarda fuera del repositorio, en `~/.directorio-empresarial/empresas.db` (en Windows, dentro del perfil del usuario). No debe compartirse una misma base SQLite a través de una carpeta sincronizada o de red para escrituras simultáneas.

Al iniciar, la aplicación guarda una copia SQLite consistente antes de usar una base existente: como máximo una copia diaria, conservando las 14 más recientes. Se encuentran en `~/.directorio-empresarial/respaldos/`. La primera ejecución con una base nueva no crea una copia vacía. Para recuperar manualmente una copia, cierra la aplicación, conserva una copia de `empresas.db` por separado y copia el archivo `.sqlite` elegido desde `respaldos` a `empresas.db`; luego inicia la aplicación y confirma los registros. La aplicación también incluye una operación de restauración que valida la copia y guarda el estado actual antes de sustituir la base.

## Capturas

<table style="border-collapse: collapse; width: 100%; text-align: center; margin-top: 16px;">
  <tr>
    <td><img src="https://github.com/user-attachments/assets/7361a8b8-b2b8-4abb-9d72-c21fc3f867ec" alt="Pantalla principal" width="400"></td>
    <td><img src="https://github.com/user-attachments/assets/49601de4-63dd-48d8-822f-0ef914a947b1" alt="Pantalla Agregar" width="400"></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/45f86402-ce64-4658-a009-2887b5b25e6f" alt="Pantalla Editar" width="400"></td>
    <td><img src="https://github.com/user-attachments/assets/6f9bd20b-f37b-458e-9bfd-bd2ba3b6291f" alt="Pantalla Ver Empresa" width="400"></td>
  </tr>
</table>

## Licencia y autoría

Licencia MIT. Autor: Yadir Garcia Cordoba ([Yadir0795](https://github.com/Yadir0795)).
