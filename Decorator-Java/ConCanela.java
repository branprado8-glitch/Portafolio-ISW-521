/**
 * CONCRETE DECORATOR (Decorador Concreto)
 *
 * Anade la responsabilidad "canela".
 */
public class ConCanela extends CafeDecorator {

    private static final double PRECIO_EXTRA = 0.25;

    public ConCanela(Cafe cafeDecorado) {
        super(cafeDecorado);
    }

    @Override
    public double getCosto() {
        return super.getCosto() + PRECIO_EXTRA;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", con canela";
    }
}
