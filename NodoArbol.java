import java.io.Serializable;

/**
 * Clase que representa un nodo de un árbol binario para el juego 20Q.
 * Si el nodo es una pregunta, sus hijos izquierdo y derecho almacenan
 * las rutas para "sí" y "no", respectivamente.
 * Si el nodo es una hoja (adivinanza), sus hijos son nulos.
 */

public class NodoArbol implements Serializable {

    private static final long serialVersionUID = 1L;

    // Texto del nodo: pregunta o nombre del objeto (animal).
    private String contenido;

    // Hijo izquierdo (respuesta "sí").
    private NodoArbol izquierdo;

    // Hijo derecho (respuesta "no").
    private NodoArbol derecho;

    /**
     * Constructor para crear un nodo con un contenido específico.
     * Inicialmente los hijos son nulos (es una hoja).
     *
     * @param contenido Pregunta o nombre del objeto.
     */
    public NodoArbol(String contenido) {
        this.contenido = contenido;
        this.izquierdo = null;
        this.derecho = null;
    }

    // Métodos de acceso y modificación

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }

    /**
     * Indica si el nodo es una hoja (no tiene hijos).
     *
     * @return true si es hoja, false en caso contrario.
     */
    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }

    @Override
    public String toString() {
        return contenido;
    }
}
