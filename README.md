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

Para abrir la aplicación desde un IDE, importa el proyecto como proyecto Maven y ejecuta `main.LibroDeContactos`. El JAR generado por `mvn package` no es autónomo; para distribuir la aplicación se utiliza el instalador de Windows descrito a continuación.

## Instalador de Windows

El flujo **Windows installer** de GitHub Actions genera un instalador `.exe` para Windows x64. Incluye un runtime de Java, agrega accesos directos al escritorio y al menú Inicio, y permite elegir la carpeta de instalación. No requiere Java ni un servidor SQLite instalado en el equipo de destino.

El flujo se ejecuta al actualizar código o `pom.xml` en `codex/modernizacion`. El instalador se publica como artefacto temporal de GitHub Actions por 14 días; no se crea una versión pública automáticamente. La creación del instalador se valida en CI, pero antes de considerar la distribución final se debe instalar y probar en un equipo Windows real.

## Ubicación de datos

La base local se guarda fuera del repositorio, en `~/.directorio-empresarial/empresas.db` (en Windows, dentro del perfil del usuario). No debe compartirse una misma base SQLite a través de una carpeta sincronizada o de red para escrituras simultáneas.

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
