/**
 * CONCRETE COMPONENT (Componente Concreto)
 *
 * Objeto base al que se le anaden responsabilidades. Define el
 * comportamiento por defecto, sin ningun agregado.
 */
public class CafeSimple implements Cafe {

    private static final double PRECIO_BASE = 1.50;

    @Override
    public double getCosto() {
        return PRECIO_BASE;
    }

    @Override
    public String getDescripcion() {
        return "Cafe simple";
    }
}
