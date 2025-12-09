# ConsumoAPIs - Buscador de Películas

Aplicación Android nativa desarrollada en Kotlin que permite buscar películas consumiendo una API externa, siguiendo el patrón de arquitectura MVVM y mejores prácticas de desarrollo moderno.

## 🚀 Características Implementadas

### 1. Funcionalidad Principal
*   **Búsqueda de Películas**: Permite al usuario introducir un título y buscar coincidencias en una base de datos externa (API estilo IMDb).
*   **Visualización de Resultados**: Muestra un listado de películas encontradas en un `RecyclerView`.
*   **Detalles por Elemento**: Cada tarjeta de película muestra:
    *   Póster (cargado dinámicamente).
    *   Título y Año de lanzamiento.
    *   Lista de Actores principales.
    *   Género y Categoría de Edad (Placeholders visuales).
*   **Interacción**: Al hacer clic en cualquier película, se redirige al usuario a la página oficial de IMDb en el navegador.

### 2. Arquitectura y Patrones (MVVM)
*   **Model-View-ViewModel (MVVM)**: Separación clara de responsabilidades.
*   **Repository Pattern**: `MovieRepository` abstrae la fuente de datos (Retrofit) del ViewModel.
*   **ViewModel**: `MainViewModel` gestiona el estado de la UI (`isLoading`, `movies`, `error`) usando `LiveData` y corrutinas (`viewModelScope`).
*   **Manejo de Estados**:
    *   Indicador de carga (`ProgressBar`) mientras se realiza la petición.
    *   Vista de "No se encontraron resultados" cuando la búsqueda es vacía.
    *   Mensajes de error (`Toast`) en caso de fallos de red.

### 3. Diseño de Interfaz (UI/UX)
*   **Cabecera Personalizada**: Título "BUSCADOR DE PELÍCULAS" con fondo negro, borde redondeado gris y texto rojo.
*   **Botón de Búsqueda Estilizado**:
    *   Fondo verde oscuro (`#006400`).
    *   Texto "Buscar" en blanco (sin mayúsculas automáticas).
    *   Tipografía estilo "Casual" (Comic Sans-like).
    *   Tamaño aumentado (+20%) y bordes redondeados (`12dp`).
*   **Layout Responsivo**: Uso de `ConstraintLayout` y `LinearLayout` con espaciados adecuados.

## 🛠️ Tecnologías y Librerías

*   **Lenguaje**: Kotlin
*   **Red**: [Retrofit 2](https://square.github.io/retrofit/) + [Gson Converter](https://github.com/google/gson) para peticiones REST y parseo JSON.
*   **Imágenes**: [Coil](https://coil-kt.github.io/coil/) para carga asíncrona de pósters.
*   **Componentes de Arquitectura**: ViewModel, LiveData, Lifecycle KTX.
*   **Concurrencia**: Kotlin Coroutines.
*   **Vistas**: RecyclerView, ConstraintLayout, Material Components.

## 📂 Estructura del Proyecto

*   `APIService`: Interfaz que define los endpoints de la API.
*   `MovieRepository`: Gestiona la comunicación con la API y devuelve resultados encapsulados (`Result`).
*   `MainViewModel`: Controla la lógica de negocio y expone los datos a la vista.
*   `MovieAdapter`: Adaptador para el RecyclerView, maneja el binding de datos y los eventos de clic.
*   `MainActivity`: Configura la UI, observa al ViewModel y maneja la navegación.

## 📝 Notas de Desarrollo

Este proyecto ha sido refactorizado paso a paso desde una implementación básica en la Activity hasta una arquitectura robusta con Repositorio y ViewModel, incluyendo mejoras visuales específicas solicitadas durante el proceso.