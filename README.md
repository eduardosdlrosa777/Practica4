Eduardo Sanchez de la Rosa
426008938
eduardosdlrosa@ciencias.unam.mx

Buen dia profesora.

Juego de las 20 Preguntas (20Q) - Árbol Binario

Este proyecto consiste en una implementación del juego "20 Preguntas" en Java. El programa utiliza un Árbol Binario de Decisión para intentar adivinar un animal en el que el usuario está pensando. Lo más destacado es su capacidad de aprendizaje: si el programa no logra adivinar, solicita información al usuario para expandir su base de conocimientos.

Estructura del Proyecto

El sistema se divide en tres componentes principales:
1. NodoArbol.java

Es la unidad básica de información del sistema. Representa cada punto de decisión o respuesta final dentro del árbol.

    Funcionalidad: Almacena el contenido (pregunta o nombre de animal) y referencias a sus hijos (izquierdo para "sí" y derecho para "no").

    Características: Implementa Serializable para permitir el almacenamiento persistente en disco. Incluye el método esHoja(), esencial para identificar si se ha llegado a una adivinanza final.

2. ArbolBinario.java

Actúa como el gestor de la estructura jerárquica y la persistencia.

    Funcionalidad: Mantiene la referencia al nodo raíz del juego.

    Métodos Clave:

        guardarEnArchivo(String nombreArchivo): Exporta el estado actual del conocimiento utilizando ObjectOutputStream.

        cargarDeArchivo(String nombreArchivo): Reconstruye el árbol desde un archivo binario (.dat), permitiendo que el juego sea persistente entre sesiones.

3. Principal.java (Contiene el método main)

Es el motor del juego y el punto de entrada de la aplicación.

    Ubicación del Main: 📍 public static void main(String[] args) se encuentra en esta clase.

    Lógica de Juego: Gestiona el ciclo de vida de la partida, el límite de 20 preguntas y la interacción por consola.

    Aprendizaje: Cuando el programa falla, solicita al usuario el animal correcto y una pregunta que lo diferencie del animal fallido, reestructurando el árbol dinámicamente.

Durante el desarrollo se identificaron y resolvieron los siguientes puntos críticos:

    Persistencia de Datos: El mayor reto fue asegurar que el árbol no se perdiera al cerrar el programa. Se resolvió mediante la serialización de objetos, permitiendo que la estructura compleja del árbol se guarde como un solo bloque de datos.

    Lógica de Reestructuración: Al aprender un nuevo animal, no basta con añadir un nodo; es necesario transformar una "hoja" antigua en una "pregunta" (nodo intermedio) y colgar de ella tanto el animal nuevo como el que ya existía.

    Normalización de Entradas: Los usuarios pueden escribir "si", "sí", "SI" o incluir espacios. Se implementó una función de limpieza de texto (esRespuestaAfirmativa) para evitar errores en el flujo de decisión.

    Límite de Preguntas: Se integró un contador (preguntasHechas) para asegurar que el programa respete la regla de las 20 preguntas y no entre en bucles infinitos en árboles muy grandes.