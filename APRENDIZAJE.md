# Registro de Aprendizaje: Proyecto ConsumoAPIs

Este documento recopila los conceptos clave, herramientas y patrones de diseño aprendidos e implementados durante el desarrollo de la aplicación "Buscador de Películas".

## 1. Comunicación de Red con Retrofit
Hemos aprendido a configurar y utilizar **Retrofit** para consumir una API REST:
*   **Definición de Interfaz**: Uso de anotaciones (`@GET`, `@Query`) para mapear endpoints de la API a funciones de Kotlin.
*   **Funciones Suspendidas**: Declaración de métodos `suspend` para realizar operaciones de red de forma asíncrona sin bloquear el hilo principal.
*   **Convertidores**: Integración de `GsonConverterFactory` para transformar automáticamente las respuestas JSON en objetos de datos (Data Classes) de Kotlin.
*   **Mapeo de Datos**: Uso de `@SerializedName` para adaptar nombres de campos JSON (ej: `#TITLE`) a convenciones de nombres de Kotlin (`title`).

## 2. Arquitectura MVVM (Model-View-ViewModel)
Implementamos una arquitectura robusta para separar la lógica de negocio de la interfaz de usuario:
*   **ViewModel**:
    *   Utilizamos `ViewModel` para mantener y gestionar los datos relacionados con la UI.
    *   Sobrevive a cambios de configuración (como la rotación de pantalla).
    *   Uso de `viewModelScope` para lanzar corrutinas ligadas al ciclo de vida del ViewModel.
*   **LiveData**:
    *   Patrón observador para comunicar cambios de datos (`movies`, `isLoading`, `error`) desde el ViewModel a la Activity de forma reactiva.
*   **Repository Pattern**:
    *   Creamos una capa de repositorio (`MovieRepository`) que actúa como intermediario.
    *   Desacopla el ViewModel de la fuente de datos concreta (Retrofit), facilitando el mantenimiento y testeo.
    *   Uso de `Result<T>` para encapsular éxito o fallo en las operaciones.

## 3. Interfaces de Usuario Dinámicas
*   **RecyclerView**:
    *   Implementación de listas eficientes mediante `Adapter` y `ViewHolder`.
    *   Personalización de celdas (`item_movie.xml`) con múltiples vistas.
    *   Manejo de eventos de clic mediante funciones lambda (`(MovieResponse) -> Unit`) pasadas al adaptador.
*   **Carga de Imágenes con Coil**:
    *   Carga asíncrona de imágenes desde URLs.
    *   Uso de funciones de extensión (`imageView.load(...)`).
    *   Gestión de placeholders y transiciones (`crossfade`).
*   **Feedback al Usuario**:
    *   Implementación de estados de carga (`ProgressBar`).
    *   Manejo de vistas vacías ("No se encontraron resultados").
    *   Notificaciones de error mediante `Toast`.

## 4. Diseño y Estilos (XML)
*   **Drawables Personalizados**: Creación de formas (`shape`) en XML para fondos con bordes redondeados y colores específicos (`bg_title.xml`).
*   **Tipografía y Estilo**:
    *   Uso de `fontFamily="sans-serif-casual"` para estilos informales.
    *   Manipulación de atributos como `textAllCaps="false"` en botones.
    *   Ajustes visuales mediante `padding`, `margin` y `Space` views.
*   **Layouts**: Combinación de `ConstraintLayout` para estructuras complejas y `LinearLayout` para distribuciones secuenciales.

## 5. Corrutinas y Hilos
*   **Dispatchers**: Aprendimos la importancia de usar `Dispatchers.IO` para operaciones de entrada/salida (red) y cómo el ciclo de vida de Android (`lifecycle-viewmodel-ktx`) facilita la gestión de hilos.

## 6. Navegación
*   **Intents Implicitos**: Uso de `Intent(Intent.ACTION_VIEW)` para abrir URLs externas (IMDb) en el navegador del sistema, conectando nuestra app con el ecosistema de Android.

---
*Documento generado automáticamente como resumen del proceso de desarrollo.*