import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * CLIENTE
 *
 * Demuestra el patron Decorator: construye pilas de decoradores en tiempo
 * de ejecucion y muestra como el JDK usa el mismo patron internamente.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println("=== PATRON DECORATOR - Ejemplo de la cafeteria ===\n");

        // 1. Objeto base, sin decorar.
        Cafe simple = new CafeSimple();
        imprimir(simple);

        // 2. Un solo decorador envolviendo el objeto base.
        Cafe conLeche = new ConLeche(new CafeSimple());
        imprimir(conLeche);

        // 3. Pila de dos decoradores. Se lee de adentro hacia afuera:
        //    CafeSimple -> ConLeche -> ConCanela
        Cafe conLecheYCanela = new ConCanela(new ConLeche(new CafeSimple()));
        imprimir(conLecheYCanela);

        // 4. Pila de tres. Anadir combinaciones NO requiere clases nuevas.
        Cafe completo = new ConChocolate(new ConCanela(new ConLeche(new CafeSimple())));
        imprimir(completo);

        // 5. El mismo decorador se puede aplicar dos veces (doble leche).
        Cafe dobleLeche = new ConLeche(new ConLeche(new CafeSimple()));
        imprimir(dobleLeche);

        // 6. Composicion decidida en TIEMPO DE EJECUCION: algo imposible
        //    de lograr con herencia estatica.
        System.out.println("\n=== Composicion dinamica en tiempo de ejecucion ===\n");
        String[] pedido = {"leche", "canela", "chocolate"};
        Cafe dinamico = new CafeSimple();
        for (String agregado : pedido) {
            dinamico = aplicarAgregado(dinamico, agregado);
        }
        imprimir(dinamico);

        demostrarDecoratorEnElJDK();
    }

    /** Fabrica que envuelve el cafe con el decorador solicitado. */
    private static Cafe aplicarAgregado(Cafe base, String agregado) {
        switch (agregado) {
            case "leche":     return new ConLeche(base);
            case "canela":    return new ConCanela(base);
            case "chocolate": return new ConChocolate(base);
            default:          return base;
        }
    }

    private static void imprimir(Cafe cafe) {
        System.out.printf("%-45s $%.2f%n", cafe.getDescripcion(), cafe.getCosto());
    }

    /**
     * El JDK aplica Decorator en varios lugares. Aqui se muestran dos casos
     * que se pueden citar durante la exposicion.
     */
    private static void demostrarDecoratorEnElJDK() throws IOException {
        System.out.println("\n=== El patron Decorator dentro del JDK ===\n");

        // java.io: BufferedReader DECORA a Reader anadiendo un buffer y
        // el metodo readLine(), sin cambiar la interfaz Reader.
        Reader origen = new StringReader("java.io es el ejemplo clasico de Decorator");
        try (BufferedReader decorado = new BufferedReader(origen)) {
            System.out.println("BufferedReader(StringReader) -> " + decorado.readLine());
        }

        // Equivalente con la entrada estandar (comentado para no bloquear):
        // BufferedReader teclado =
        //         new BufferedReader(new java.io.InputStreamReader(System.in));

        // java.util.Collections: unmodifiableList DECORA la lista original
        // anadiendo el control de solo-lectura.
        List<String> original = new ArrayList<>();
        Collections.addAll(original, "Component", "Decorator", "ConcreteDecorator");
        List<String> soloLectura = Collections.unmodifiableList(original);
        try {
            soloLectura.add("no permitido");
        } catch (UnsupportedOperationException e) {
            System.out.println("Collections.unmodifiableList(...) -> "
                    + "bloqueo la escritura con UnsupportedOperationException");
        }
        System.out.println("Contenido de la lista decorada: " + soloLectura);
    }
}
