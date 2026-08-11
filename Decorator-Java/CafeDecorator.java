/**
 * DECORATOR (Decorador abstracto)
 *
 * Implementa la misma interfaz Cafe y ademas MANTIENE UNA REFERENCIA a un
 * objeto Cafe (composicion). Esa doble relacion -implementa Component y a la
 * vez lo compone- es la esencia estructural del patron.
 *
 * Por defecto delega todas las llamadas al objeto envuelto. Los decoradores
 * concretos solo sobrescriben lo que necesitan modificar, evitando repetir
 * el codigo de delegacion en cada subclase.
 */
public abstract class CafeDecorator implements Cafe {

    /** El objeto envuelto. Puede ser un CafeSimple u otro decorador. */
    protected final Cafe cafeDecorado;

    protected CafeDecorator(Cafe cafeDecorado) {
        if (cafeDecorado == null) {
            throw new IllegalArgumentException("El cafe a decorar no puede ser null");
        }
        this.cafeDecorado = cafeDecorado;
    }

    @Override
    public double getCosto() {
        return cafeDecorado.getCosto();
    }

    @Override
    public String getDescripcion() {
        return cafeDecorado.getDescripcion();
    }
}
