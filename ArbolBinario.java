import java.io.*;

/**
 * Árbol binario que almacena las preguntas y respuestas del juego 20Q.
 * Implementa Serializable para guardar/cargar el estado completo del árbol.
 */
public class ArbolBinario implements Serializable {

    private static final long serialVersionUID = 1L;

    // Raíz del árbol.
    private NodoArbol raiz;

    /**
     * Constructor por defecto. Inicializa el árbol vacío.
     */
    public ArbolBinario() {
        this.raiz = null;
    }

    /**
     * Establece la raíz del árbol.
     *
     * @param raiz Nuevo nodo raíz.
     */
    public void setRaiz(NodoArbol raiz) {
        this.raiz = raiz;
    }

    /**
     * Obtiene la raíz actual del árbol.
     *
     * @return Nodo raíz.
     */
    public NodoArbol getRaiz() {
        return raiz;
    }

    /**
     * Guarda el árbol completo en un archivo utilizando serialización.
     *
     * @param nombreArchivo Nombre (o ruta) del archivo donde se guardará el árbol.
     */
    public void guardarEnArchivo(String nombreArchivo) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            salida.writeObject(this);
            System.out.println("Banco de preguntas guardado exitosamente en " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al guardar el árbol: " + e.getMessage());
        }
    }

    /**
     * Carga un árbol binario desde un archivo serializado.
     * Si el archivo no existe o hay un error, devuelve null.
     *
     * @param nombreArchivo Nombre del archivo a cargar.
     * @return Objeto ArbolBinario cargado, o null si no se pudo cargar.
     */
    public static ArbolBinario cargarDeArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            return null;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            return (ArbolBinario) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar el árbol: " + e.getMessage());
            return null;
        }
    }
}
