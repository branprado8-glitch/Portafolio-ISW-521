/**
 * COMPONENT (Componente)
 *
 * Interfaz comun que implementan tanto el objeto base (ConcreteComponent)
 * como todos los decoradores. Es la pieza clave del patron: gracias a que
 * ambos comparten esta interfaz, el cliente no distingue entre un objeto
 * decorado y uno sin decorar.
 */
public interface Cafe {

    /** Costo total del cafe, incluyendo los agregados aplicados. */
    double getCosto();

    /** Descripcion legible del cafe y sus agregados. */
    String getDescripcion();
}
