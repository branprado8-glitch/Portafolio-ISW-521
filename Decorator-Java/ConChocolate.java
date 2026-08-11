/**
 * CONCRETE DECORATOR (Decorador Concreto)
 *
 * Anade la responsabilidad "chocolate". Agregar un nuevo decorador NO obliga
 * a modificar ninguna clase existente: eso es el Principio Abierto/Cerrado
 * en accion.
 */
public class ConChocolate extends CafeDecorator {

    private static final double PRECIO_EXTRA = 0.75;

    public ConChocolate(Cafe cafeDecorado) {
        super(cafeDecorado);
    }

    @Override
    public double getCosto() {
        return super.getCosto() + PRECIO_EXTRA;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", con chocolate";
    }
}
