# Agenda Personal - Prototipo Android

## Funcionalidad
- Permite registrar eventos con título, fecha y descripción.
- Lista los eventos registrados, aplicando orden y filtro.
- Muestra el último evento registrado por id.
- Interoperabilidad entre Kotlin y Java (clase Evento en Java, lógica en Kotlin).

## Características de Kotlin
- Uso de `var`, `val`, `lateinit` y Null Safety.
- Uso de `List`, `filter`, `sortedBy` y lambdas.
- Uso de `Companion Object` para manejo de ids únicos.
- Uso de funciones estándar: `let`, `apply`, `also`.
- Uso de `when` para control de flujo.
- Uso de `data class` para la clase Evento.
- Funciones de extensión para mejorar la legibilidad.
- Uso de `findViewById` con casting implícito.
- Uso de `setOnClickListener` con lambda.
- Uso de `SimpleDateFormat` para manejo de fechas.
- Uso de `Toast` para notificaciones.
- Uso de `ArrayAdapter` para listas.
- Uso de `Intent` para navegación entre actividades.
- Uso de `Bundle` para pasar datos entre actividades.
- Uso de `lateinit` para inicialización tardía de variables.

## Diferencias observadas entre Kotlin y Java
- Kotlin permite Null Safety y sintaxis más concisa (val/var, funciones lambda).
- Kotlin soporta funciones de extensión y Companion Object, Java no.
- Interoperabilidad: puedes usar clases Java directamente en Kotlin.
- Kotlin facilita el manejo de listeners y estructuras de datos.


## Documentación adicional
- El código contiene comentarios explicativos sobre las características de Kotlin y su integración con Java.


