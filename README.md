
# 🐸 SanaSana

> Cuídese pues. Porque no todo se cura tomando agüita.

Aplicación móvil Android para el monitoreo físico, la gestión local de pacientes y la consulta y envío de reportes mediante servicios web.

## 👨‍💻 Autor

- **Andrés Esteban Giraldo Giraldo**
- Ingeniería Electrónica
- Universidad Tecnológica de Pereira (UTP)
- Desarrollo de Aplicativos Móviles
- Proyecto Integrador Final — 2026

## 📋 Descripción del proyecto

SanaSana es una aplicación desarrollada en Kotlin y Jetpack Compose que integra tres funcionalidades principales mediante una arquitectura MVVM.

El proyecto combina el acceso a sensores del dispositivo, el almacenamiento persistente de información mediante SQLite y la comunicación con una API REST utilizando operaciones asíncronas.

La aplicación cuenta con una identidad visual propia, inspirada en la expresión popular "Sana, sana, colita de rana", incorporando elementos relacionados con la salud, la tecnología y la cultura colombiana.

## 🚀 Funcionalidades

### 1. Monitoreo físico

- Captura del acelerómetro mediante SensorManager.
- Visualización de los ejes X, Y y Z en tiempo real.
- Cálculo de la magnitud total de aceleración.
- Gestión del estado mediante StateFlow.
- Activación y liberación del sensor mediante DisposableEffect.
- Control del ciclo de vida para evitar el consumo innecesario de batería.

### 2. Gestión local de pacientes

- Registro del nombre, edad y documento.
- Almacenamiento persistente mediante Room Database y SQLite.
- Consulta reactiva utilizando Flow.
- Validación de campos y documentos duplicados.
- Visualización de registros mediante LazyColumn.
- Eliminación individual con diálogo de confirmación.

### 3. Consultas y reportes en red

- Consumo de la API REST JSONPlaceholder.
- Consulta de publicaciones mediante GET.
- Envío de reportes mediante POST.
- Conversión de datos JSON utilizando GsonConverterFactory.
- Operaciones asíncronas con corrutinas.
- Manejo de estados Cargando, Éxito y Error mediante una sealed interface.
- Recuperación ante errores de conexión.

## 🛠️ Tecnologías utilizadas

| Tecnología | Aplicación |
|---|---|
| Kotlin | Lenguaje de programación |
| Jetpack Compose | Interfaz gráfica declarativa |
| Material 3 | Componentes y diseño visual |
| MVVM | Arquitectura del sistema |
| Navigation Compose | Navegación entre pestañas |
| Room Database | Persistencia local |
| SQLite | Base de datos |
| Retrofit | Comunicación HTTP |
| Gson | Conversión de datos JSON |
| Corrutinas | Operaciones asíncronas |
| StateFlow y Flow | Gestión reactiva de datos |
| SensorManager | Acceso al acelerómetro |
| KSP | Procesamiento de anotaciones |
| Git y GitHub | Control de versiones |

## 🏗️ Arquitectura MVVM

La aplicación separa la interfaz gráfica, la lógica de presentación y las fuentes de datos para facilitar el mantenimiento y la organización del código.

```mermaid
flowchart TD
    A["View - Jetpack Compose"]
    B["ViewModel - StateFlow"]
    C["SensorManager"]
    D["Room DAO"]
    E["Retrofit API"]
    F[("SQLite")]
    G["JSONPlaceholder"]

    A -->|Eventos del usuario| B
    B -->|Estados de interfaz| A
    A -->|Gestion del ciclo de vida| C
    C -->|Lecturas X Y Z| B
    B -->|Insertar y eliminar| D
    D --> F
    F --> D
    D -->|Flow reactivo| B
    B -->|Corrutinas| E
    E <-->|GET y POST| G
    E -->|Respuesta HTTP| B
```

### Estructura de paquetes

```text
com.example.sanasana/
├── data/
│   ├── local/
│   │   ├── PacienteEntity.kt
│   │   ├── PacienteDao.kt
│   │   └── SanaSanaDatabase.kt
│   └── remote/
│       ├── ReporteApi.kt
│       └── RetrofitClient.kt
├── model/
│   ├── DatosAcelerometro.kt
│   ├── Reporte.kt
│   └── EstadoRed.kt
├── navigation/
│   ├── Pantalla.kt
│   └── NavegacionPrincipal.kt
├── view/
│   ├── MonitoreoScreen.kt
│   ├── PacientesScreen.kt
│   └── ReportesScreen.kt
├── viewmodel/
│   ├── MonitoreoViewModel.kt
│   ├── PacientesViewModel.kt
│   └── ReportesViewModel.kt
├── ui/
│   └── theme/
└── MainActivity.kt
```

## 📱 Evidencias de funcionamiento

### Pantallas principales

| Monitoreo físico | Gestión de pacientes | Reportes en red |
|:---:|:---:|:---:|
| <img src="capturas/monitoreo.png" width="230" alt="Monitoreo físico"> | <img src="capturas/pacientes.png" width="230" alt="Gestión de pacientes"> | <img src="capturas/reportes_get.png" width="230" alt="Reportes GET"> |

### Eliminación de pacientes y envío de reportes

| Eliminación en Room | Solicitud POST |
|:---:|:---:|
| <img src="capturas/eliminacion_paciente.png" width="250" alt="Eliminación de paciente"> | <img src="capturas/reportes_post.png" width="250" alt="Reporte enviado"> |

### Manejo de errores e identidad visual

| Error de conexión | Icono de SanaSana |
|:---:|:---:|
| <img src="capturas/error_red.png" width="250" alt="Error de conexión"> | <img src="capturas/icono_sanasana.png" width="250" alt="Icono SanaSana"> |

### Gestión del ciclo de vida del sensor

La siguiente evidencia muestra los mensajes de activación y liberación del acelerómetro mediante Logcat.

![Ciclo de vida del acelerómetro](capturas/ciclo_vida_sensor.png)

## 🌐 API REST

El servicio utilizado es JSONPlaceholder:

https://jsonplaceholder.typicode.com/

| Método | Endpoint | Función |
|---|---|---|
| GET | /posts | Consultar reportes |
| POST | /posts | Enviar un nuevo reporte |

JSONPlaceholder es una API de prueba que simula la creación de publicaciones. Los registros enviados mediante POST no se almacenan permanentemente en el servidor, por lo que SanaSana conserva temporalmente las respuestas dentro del ViewModel.

Los pacientes registrados localmente sí permanecen almacenados mediante Room y SQLite.

## 🧪 Pruebas funcionales

Las pruebas realizadas abarcan:

- Navegación entre las tres pestañas.
- Lecturas del acelerómetro en tiempo real.
- Liberación del sensor al abandonar la pantalla.
- Registro y eliminación de pacientes.
- Persistencia de los registros locales.
- Validación de documentos duplicados.
- Consultas GET y envíos POST.
- Manejo de errores de conexión.
- Conservación del estado al navegar.

## ⚙️ Instalación y ejecución

1. Clonar este repositorio.
2. Abrir el proyecto SanaSana en Android Studio.
3. Sincronizar las dependencias de Gradle.
4. Configurar un emulador o conectar un dispositivo Android.
5. Ejecutar el proyecto mediante el botón Run.

### Requisitos técnicos

- Android Studio compatible con AGP 9.4.1.
- Android SDK 37.
- Android 8.0 o superior (API 26).
- Conexión a Internet para las funciones de reportes.
- Dispositivo con acelerómetro o emulador con sensores virtuales.

## 🎨 Identidad visual

El logo de SanaSana combina un corazón, una línea de pulso, ojos de rana y los colores de la bandera colombiana.

La interfaz utiliza una paleta de colores verdes, componentes Material 3 y soporte para modo claro y oscuro.

## ⚠️ Alcance académico

SanaSana es un proyecto académico de demostración y no constituye un dispositivo médico ni una herramienta de diagnóstico clínico.

Las pruebas se realizan con datos ficticios. No se deben introducir datos personales o historias clínicas reales en los servicios de prueba.

---

**SanaSana — Universidad Tecnológica de Pereira, 2026.**

🐸 Cuídese pues.
