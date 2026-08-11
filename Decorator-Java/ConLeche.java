/**
 * CONCRETE DECORATOR (Decorador Concreto)
 *
 * Anade la responsabilidad "leche". Note el patron en cada metodo:
 * primero delega en el objeto envuelto (super) y luego agrega su extra.
 */
public class ConLeche extends CafeDecorator {

    private static final double PRECIO_EXTRA = 0.50;

    public ConLeche(Cafe cafeDecorado) {
        super(cafeDecorado);
    }

    @Override
    public double getCosto() {
        return super.getCosto() + PRECIO_EXTRA;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", con leche";
    }
}
