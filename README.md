# 📒 Directorio Empresarial

**Directorio Empresarial** es una aplicación de escritorio desarrollada en **Java Swing**, pensada para centralizar en un solo lugar la información de contacto de distintas empresas (cédulas, teléfonos, correos y contraseñas relacionadas).  

Nació como solución a un problema real en una empresa de contabilidad, donde se gestionaban 5 o 6 archivos Excel distintos para almacenar datos dispersos que cambian constantemente. Con esta app, toda la información se encuentra organizada, validada y accesible desde una interfaz limpia y moderna.

---

## ✨ Características principales

- **Interfaz moderna con Swing**:  
  - Botones personalizados de cerrar y minimizar (con cambios de color al pasar el mouse).  
  - Campos de texto con placeholders dinámicos que desaparecen al escribir y se restauran si quedan vacíos.  
  - Separadores (`JSeparator`) que imitan formularios modernos.  
  - Validaciones visuales: los campos obligatorios cambian a color rojo si no se rellenan.  

- **Formularios disponibles**:  
  1. **Pantalla principal**: acceso a todas las funciones.  
  2. **Agregar empresa**: formulario para registrar una nueva empresa con sus datos.  
  3. **Editar/Eliminar empresa**: selección por cédula (usada como ID), con datos editables y opción de eliminar.  
  4. **Ver empresa**: muestra los datos en modo solo lectura.  
     - Al hacer click en un campo, el contenido se **copia automáticamente al portapapeles**, mostrando un mensaje de confirmación.  

- **Persistencia de datos**:  
  - Los registros se guardan en un **archivo binario** para mantenerlos entre ejecuciones.  

- **Buenas prácticas en la organización del código**:  
  - `gui`: formularios y componentes visuales.  
  - `empresa`: modelo, gestión y validación de datos.  
  - `util`: utilidades como `PlaceHolderManager` y `ClickParaCopiar`.  
  - `main`: punto de entrada de la aplicación.  

---

## 🛠️ Tecnologías utilizadas

- **Java SE 21 (Eclipse Temurin, HotSpot, LTS)**.  
- **Swing** (interfaz gráfica).  
- **Programación Orientada a Objetos (OOP)**.  
- **Eventos y listeners personalizados en GUI**.  
- **Manejo de archivos binarios** para persistencia de datos.  

---

## 🚀 Instalación y uso

### Opción 1: Ejecutar directamente
1. Ve a la pestaña **[Releases](../../releases)** del repositorio.  
2. Descarga el archivo `DirectorioEmpresarial.exe`.  
3. Ejecuta el programa — no necesitas instalar Java, ya que el ejecutable incluye un **JRE portátil (Java 21 LTS)**.  

### Opción 2: Compilar desde el código
1. Clona el repositorio:  
   ```bash
   git clone https://github.com/Yadir0795/DirectorioEmpresarial.git
   cd DirectorioEmpresarial

### 📸 Capturas de pantalla

<table style="border-collapse: collapse; width: 100%; text-align: center; margin-top: 16px;">
  <tr>
    <td style="background-color: #222; padding: 10px; border: 4px solid #000; border-radius: 12px;">
      <img src="https://github.com/user-attachments/assets/7361a8b8-b2b8-4abb-9d72-c21fc3f867ec" alt="Pantalla principal" width="400" height="400" style="border-radius: 8px;">
    </td>
    <td style="background-color: #222; padding: 10px; border: 4px solid #000; border-radius: 12px;">
      <img src="https://github.com/user-attachments/assets/49601de4-63dd-48d8-822f-0ef914a947b1" alt="Pantalla Agregar" width="400" height="400" style="border-radius: 8px;">
    </td>
  </tr>
  <tr>
    <td style="background-color: #222; padding: 10px; border: 4px solid #000; border-radius: 12px; margin-top: 16px;">
      <img src="https://github.com/user-attachments/assets/45f86402-ce64-4658-a009-2887b5b25e6f" alt="Pantalla Editar" width="400" height="400" style="border-radius: 8px;">
    </td>
    <td style="background-color: #222; padding: 10px; border: 4px solid #000; border-radius: 12px; margin-top: 16px;">
      <img src="https://github.com/user-attachments/assets/6f9bd20b-f37b-458e-9bfd-bd2ba3b6291f" alt="Pantalla Ver Empresa" width="400" height="400" style="border-radius: 8px;">
    </td>
  </tr>
</table>


### 📜 Licencia

Este proyecto está bajo la licencia MIT.
Puedes usarlo, modificarlo y compartirlo libremente, siempre dando crédito al autor original.

### 👤 Autor

Yadir Garcia Cordoba

📧 Correo: yadirgarciacordoba@gmail.com

🐙 GitHub: Yadir0795
