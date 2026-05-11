import java.util.Scanner;

/** Clase principal del juego de las 20 preguntas (20Q).  Utiliza un árbol
 * binario para formular preguntas y aprender nuevas entidades cuando no
 * adivina correctamente.  Tema por defecto: Animales.
 */
public class Principal {

    // Nombre del archivo donde se persiste el banco de preguntas.
    private static final String ARCHIVO_BANCO = "bancoPreguntas.dat";

    // Límite máximo de preguntas permitido por partida.
    private static final int MAX_PREGUNTAS = 20;

	/** Crea un árbol inicial con algunas preguntas y animales predefinidos,
	 * útil cuando no existe un archivo de banco previo.
     *
	 * @return Árbol binario con el conocimiento inicial.
     */
    private static ArbolBinario crearArbolInicial() {
        ArbolBinario arbol = new ArbolBinario();

        // Construcción del árbol de ejemplo (tema: animales)
        NodoArbol raiz = new NodoArbol("¿Es un mamífero?");

        // Rama "sí" para mamíferos
        NodoArbol viveEnAgua = new NodoArbol("¿Vive en el agua?");
        viveEnAgua.setIzquierdo(new NodoArbol("delfín"));
        viveEnAgua.setDerecho(new NodoArbol("perro"));

        // Rama "no" para no mamíferos
        NodoArbol esAve = new NodoArbol("¿Es un ave?");
        NodoArbol puedeVolar = new NodoArbol("¿Puede volar?");
        puedeVolar.setIzquierdo(new NodoArbol("paloma"));
        puedeVolar.setDerecho(new NodoArbol("pingüino"));
        esAve.setIzquierdo(puedeVolar);
        esAve.setDerecho(new NodoArbol("salmón"));  // en caso de no ser ave, asumimos pez

        raiz.setIzquierdo(viveEnAgua);
        raiz.setDerecho(esAve);

        arbol.setRaiz(raiz);
        return arbol;
    }

	/** Normaliza la entrada del usuario: elimina espacios, convierte a
	 * minúsculas y acepta tanto "sí" como "si" sin tilde.
     *
	 * @param entrada Texto ingresado por el usuario.  @return true si
	 * representa una respuesta afirmativa, false en caso contrario.
     */
    private static boolean esRespuestaAfirmativa(String entrada) {
        String limpia = entrada.trim().toLowerCase();
        return limpia.equals("si") || limpia.equals("sí");
    }

    public static void main(String[] args) {
        // Intentar cargar un árbol existente; si no hay, crear uno inicial.
        ArbolBinario arbol = ArbolBinario.cargarDeArchivo(ARCHIVO_BANCO);
        if (arbol == null) {
            System.out.println("No se encontró un banco previo. Creando árbol inicial...");
            arbol = crearArbolInicial();
        }

        Scanner scanner = new Scanner(System.in);
        boolean jugarDeNuevo = true;

        System.out.println("=== Bienvenido al juego de las 20 preguntas ===");
        System.out.println("Tema: Animales. Piensa en un animal y responde sí/no.");

        while (jugarDeNuevo) {
            // Iniciar una partida
            NodoArbol actual = arbol.getRaiz();
            NodoArbol padre = null;
            boolean esHijoIzquierdo = false;
            int preguntasHechas = 0;

            System.out.println("\n--- Nueva partida ---");
            System.out.println("Piensa en un animal y presiona Enter cuando estés listo...");
            scanner.nextLine(); // consumir Enter

            // Recorrer el árbol mientras no se llegue a una hoja
            while (actual != null && !actual.esHoja()) {
                // Verificar límite de preguntas antes de preguntar
                if (preguntasHechas >= MAX_PREGUNTAS) {
                    System.out.println("He alcanzado el límite de " + MAX_PREGUNTAS + " preguntas. No puedo adivinar.");
                    break; // salir sin actualizar
                }

                System.out.print(actual.getContenido() + " >> ");
                String respuesta = scanner.nextLine().trim();
                preguntasHechas++;

                padre = actual;
                if (esRespuestaAfirmativa(respuesta)) {
                    actual = actual.getIzquierdo();
                    esHijoIzquierdo = true;
                } else {
                    actual = actual.getDerecho();
                    esHijoIzquierdo = false;
                }
            }

            // Si salimos por límite, no continuamos con la adivinanza
            if (preguntasHechas >= MAX_PREGUNTAS && (actual == null || !actual.esHoja())) {
                System.out.println("Límite de preguntas alcanzado. Fin de la partida.");
            } else if (actual == null) {
                // Caso inesperado: el árbol tiene un hueco (no debería ocurrir)
                System.out.println("No tengo suficiente información. No puedo adivinar.");
            } else {
                // Llegamos a una hoja: intentamos adivinar
                if (preguntasHechas >= MAX_PREGUNTAS) {
                    System.out.println("Límite de preguntas alcanzado. No puedo hacer la pregunta final.");
                } else {
                    System.out.print("¿Es " + actual.getContenido() + "? >> ");
                    String respuesta = scanner.nextLine().trim();
                    preguntasHechas++;

                    if (esRespuestaAfirmativa(respuesta)) {
                        System.out.println("¡Adiviné! ¡Gané!");
                    } else {
                        // Fallo en la adivinanza
                        if (preguntasHechas < MAX_PREGUNTAS) {
                            // Espacio para aprender
                            System.out.println("No pude adivinar. :(");
                            System.out.print("¿Cuál era tu animal? >> ");
                            String nuevoObjeto = scanner.nextLine().trim();
                            System.out.print("Dame una pregunta cuya respuesta sea 'sí' para " +
                                    nuevoObjeto + " y 'no' para " + actual.getContenido() + ": >> ");
                            String nuevaPregunta = scanner.nextLine().trim();

                            // Preguntar al usuario la respuesta correcta para el nuevo objeto
                            System.out.print("¿" + nuevoObjeto + " " + nuevaPregunta + "? (sí/no) >> ");
                            String respNueva = scanner.nextLine().trim();

                            // Crear los nuevos nodos
                            NodoArbol nodoPregunta = new NodoArbol(nuevaPregunta);
                            NodoArbol nodoViejo = new NodoArbol(actual.getContenido());
                            NodoArbol nodoNuevo = new NodoArbol(nuevoObjeto);

                            if (esRespuestaAfirmativa(respNueva)) {
                                nodoPregunta.setIzquierdo(nodoNuevo);   // sí -> nuevo
                                nodoPregunta.setDerecho(nodoViejo);     // no -> viejo
                            } else {
                                nodoPregunta.setIzquierdo(nodoViejo);   // sí -> viejo
                                nodoPregunta.setDerecho(nodoNuevo);     // no -> nuevo
                            }

                            // Reemplazar la hoja en el árbol
                            if (padre == null) {
                                // La raíz era una hoja (árbol de un solo nodo)
                                arbol.setRaiz(nodoPregunta);
                            } else {
                                if (esHijoIzquierdo) {
                                    padre.setIzquierdo(nodoPregunta);
                                } else {
                                    padre.setDerecho(nodoPregunta);
                                }
                            }

                            System.out.println("He aprendido. La próxima vez lo recordaré.");
                        } else {
                            // Ya se usaron 20 preguntas, no se puede aprender
                            System.out.println("He fallado después de " + MAX_PREGUNTAS +
                                    " preguntas. No puedo aprender esta vez.");
                        }
                    }
                }
            }

            // Preguntar si desea jugar otra vez
            System.out.print("\n¿Quieres jugar otra vez? (sí/no) >> ");
            String otra = scanner.nextLine().trim();
            jugarDeNuevo = esRespuestaAfirmativa(otra);
        }

        // Guardar el estado actual del árbol antes de salir
        arbol.guardarEnArchivo(ARCHIVO_BANCO);
        System.out.println("¡Gracias por jugar! Hasta luego.");
        scanner.close();
    }
}
