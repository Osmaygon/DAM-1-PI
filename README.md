# ProyectoIntegradorDAM
Proyecto Integrador realizado por el grupo de alumnos "Óscar² Fernández² Rus" *(Óscar Fernández, Óscar Mayoral, Victor Fernández, Gabriel Rus)* de primero de DAM de la Universidad Europea de Madrid


# Manual de Usuario  
**Aplicación de Gestión de Incidencias Universitarias**

---

## Índice

1. [Introducción](#1-introducción)
2. [Tecnologías utilizadas](#2-tecnologias-utilizadas)  
3. [Acceso a la aplicación](#3-acceso-a-la-aplicación)
4. [Requisitos de hardware](#4-requisitos-de-hardware).
5. [Estructura del proyecto](#5-estructura-del-proyecto).
6. [Panel de usuario y botones](#6-panel-de-usuario)  
7. [Reportar una incidencia](#7-reportar-una-incidencia)  
8. [Estados de las inciencias](#8-estados-de-las-incidencias)   
9. [Cierre de sesión](#9-cierre-de-sesión)
10. [Ayuda](#10-Pestaña-de-ayuda)
---

## 1. Introducción

### 1.1.Esta aplicación permite a los estudiantes y personal de una universidad:

- Reportar incidencias que ocurran en el campus.
- Consultar incidencias de otros usuarios.
- Interactuar con ellas (dar “like”, marcarlas como favoritas o recibir notificaciones).
- Ver su evolución según el estado: **Pendiente**, **En proceso** o **Resuelta**.

---

## 2. Tecnologías utilizadas
- **Eclipse IDE for Java Developers**
- **WindowBuilder**
- **Oracle Database**
- **Git**
- **GitHub**

---

  
## 3. Acceso a la aplicación

### 3.1. Inicia la aplicación.
### 3.2. En la pantalla de **Inicio de sesión**, ingresa tus credenciales:
   - Correo electrónico
   - Contraseña
### 3.3. Si no tienes cuenta, pulsa en **¿Todavía no tienes cuenta? ** para crear una.

---

## 4. Requisitos de hardware

### 4.1. Procesador (CPU)
- Cualquier procesador **Dual-Core (doble núcleo)** que funcione a **1.0 GHz o superior**.  
  **Ejemplos:**  
  - Intel Celeron  
  - Intel Pentium  
  - AMD Athlon II X2  
  - Modelos antiguos de Intel Core 2 Duo

### 4.2. Memoria RAM
- **2 GB**
  
### 4.3. Almacenamiento (Disco Duro)
- **Tipo:** HDD (Disco Duro Tradicional) o SSD  
- **Espacio Libre:** Al menos **500 MB** de espacio libre en disco  

### 4.4. Tarjeta Gráfica (GPU)
- Cualquier **tarjeta gráfica integrada básica** que sea compatible con el sistema operativo

### 4.5. Pantalla
- **Resolución mínima:** 800x600 píxeles

### 4.6. Conexión de Red
- **No necesaria** si la base de datos (como MySQL/MariaDB en XAMPP) se ejecuta localmente en el mismo equipo  
- Si se conecta a una base de datos remota: una **conexión a Internet básica** (ADSL/Fibra de baja velocidad o Wi-Fi) será suficiente

---


## 5. Estructura del Proyecto: Basado en el patrón **MVC** (Modelo - Vista - Controlador)

### 5.1. Modelo
Contiene las clases que representan la **lógica de datos** o **entidades del sistema**.

- `Modelo.java`

---

### 5.2. Vista
Contiene las clases encargadas de la **interfaz gráfica de usuario (GUI)**.

- `_00_Ayuda.java`
- `_01_PPSinSesion.java`
- `_02_Registro.java`
- `_03_InicioSesion.java`
- `_04_PreguntasSeguridad.java`
- `_05_NuevaContraseña.java`
- `_06_PPSesionUsuario.java`
- `_07_MisIncidencias.java`
- `_08_CrearIncidencia.java`
- `_09_Notificaciones.java`
- `_10_PerfilUsuario.java`
- `_11_IncidenciaIndividual.java`
- `_12_PPSesionAdmin.java`
- `_13_Estadisticas.java`
- `_14_PanelModificacion.java`
- `VentanaConfiguracion.java`
- `Vista.java`

---

### 5.3. Controlador
Contiene la lógica de **control y coordinación** entre el modelo y la vista.

- `Controlador.java`
- `Main.java` *(punto de entrada del programa)*

---

### 5.4. Configuración
Contiene clases relacionadas con la **configuración de la base de datos** u otros aspectos del entorno.

- `ConfiguracionBD.java`

---

### 5.5. Otros directorios

- `img/` – Recursos gráficos o imágenes utilizadas en la interfaz.
- `doc/` – Documentación del proyecto.
- `jars/` – Librerías externas (archivos `.jar`).
- `Script/` – Scripts auxiliares.
- `config.ini` – Archivo de configuración.

## 6. Panel de usuario

Una vez dentro, verás tu **panel principal** con lo siguiente:
### 6.1. Se mostrará una lista de todas las incidencias públicas.
### 6.2. Cada incidencia muestra:
   - Descripción
   - Fecha
   - Número de “likes”
   - Estado actual
   - Podrás utilizar los filtros de la parte superior para filtrar las incidencias según tus requisitos.
   - También tienes distintos botones en la parte derecha y en la parte superior:

### 6.3. Botones de la parte derecha: 
   - **Me gusta** botón mediante el cual puedes dar me gusta a las incidencias y que suban en el ranking.
   - **Favoritos** botón mediante el cual podrás añadir una incidencia a tu lista de favoritos.
   - **Notificar** botón mediante el cual podrás añadir una incidencia a tu lista de notificaciones para que te avise si cambia el estado de la incidencia.
   - **Estado** botón mediante el cual podrás sugerir un cambio en el estado de una incidencia.

### 6.4. Botones superiores:
- **Inicio** botón mediante el cual puedes regresar a la vista principal desde cualquier otra vista
- **Mis incidencias** botón mediante el cual podrás ver las incidencias publicadas por ti.
- **Reportar incidencia** botón mediante el cual podrás acceder a la vista para publicar una nueva incidencia
- **Notificaciones** botón mediante el cual puedes acceder a la vista de notificaciones donde podrás ver las incidencias que tengas marcadas para notificarte, las que tengas marcadas como favoritas y  la evolución de su estado
- **Nombre de usuario** botón mediante el cual puedes acceder a tu perfil de usuario

---

## 7. Reportar una incidencia

### 7.1. Pulsa en **Reportar incidencia**.
### 7.2. Rellena los campos del formulario:
   - Título o descripción
   - Fecha (se asigna automáticamente)
   - Edificio, piso y aula (opcional)
   - Ubicación/Campus (obligatorio)
   - Imagen (opcional)
### 7.3. Pulsa **Enviar**.
### 7.4. La incidencia quedará en estado **Pendiente** por defecto.

## 8. Estados de las incidencias

### 8.1. Cada incidencia puede tener uno de los siguientes estados:

-  **Pendiente**: La incidencia ha sido reportada pero aún no revisada.
-  **En proceso**: Un responsable está trabajando en la resolución.
-  **Resuelta**: El problema ha sido solucionado.

### 8.2. Los cambios de estado son gestionados por administradores.

---

## 9. Cierre de sesión

### 9.1. Desde cualquier pantalla, pulsa el botón **Cerrar sesión**.
- Serás redirigido a la pantalla de inicio.

---

## 10. Pestaña de ayuda
### 10.1. Desde cualquier pantalla, pulsa el botón **Ayuda** 

- Si tienes problemas técnicos o dudas, en el apartado Ayuda se muestran un listado de preguntas frecuentes y respuestas a la mismas para poder aclarar cualquier tipo de cuestión o duda relacionada con el funcionamiento y componentes de la aplicación.
