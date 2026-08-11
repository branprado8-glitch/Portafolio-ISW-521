# Patrón Decorator (GoF) — Ejemplo en Java

Implementación del patrón de diseño estructural **Decorator** para la asignación de Patrones de Diseño.

## Descripción del patrón

El patrón Decorator permite **añadir responsabilidades a un objeto de forma dinámica**, en tiempo de ejecución, envolviéndolo en objetos "wrapper" que comparten su misma interfaz. Es una alternativa flexible a la herencia para extender comportamiento.

## Participantes

| Rol GoF | Clase en este proyecto |
|---|---|
| Component | `Cafe` (interfaz) |
| ConcreteComponent | `CafeSimple` |
| Decorator | `CafeDecorator` (clase abstracta) |
| ConcreteDecorator | `ConLeche`, `ConCanela`, `ConChocolate` |
| Cliente | `Main` |

## Diagrama de clases

```
        ┌───────────────────┐
        │   «interface»     │
        │       Cafe        │
        ├───────────────────┤
        │ + getCosto()      │
        │ + getDescripcion()│
        └─────────▲─────────┘
                  │ implements
        ┌─────────┴──────────┐
        │                    │
┌───────────────┐   ┌────────────────────┐
│  CafeSimple   │   │   CafeDecorator    │◆──┐
│(ConcreteComp.)│   │    «abstract»      │   │ tiene-un Cafe
└───────────────┘   ├────────────────────┤   │ (composición)
                    │ # cafeDecorado:Cafe│───┘
                    └─────────▲──────────┘
                              │ extends
              ┌───────────────┼───────────────┐
      ┌───────────────┐ ┌─────────────┐ ┌──────────────┐
      │   ConLeche    │ │  ConCanela  │ │ ConChocolate │
      └───────────────┘ └─────────────┘ └──────────────┘
```

La relación clave: `CafeDecorator` **implementa** `Cafe` y a la vez **contiene** un `Cafe`.

## Estructura del proyecto

```
.
├── Cafe.java            # Component: interfaz común
├── CafeSimple.java      # ConcreteComponent: objeto base ($1.50)
├── CafeDecorator.java   # Decorator abstracto: guarda y delega al objeto envuelto
├── ConLeche.java        # ConcreteDecorator (+$0.50)
├── ConCanela.java       # ConcreteDecorator (+$0.25)
├── ConChocolate.java    # ConcreteDecorator (+$0.75)
├── Main.java            # Cliente: demostración
└── README.md
```

```bash
javac *.java
java Main
```

## Salida esperada

```
=== PATRON DECORATOR - Ejemplo de la cafeteria ===

Cafe simple                                   $1.50
Cafe simple, con leche                        $2.00
Cafe simple, con leche, con canela            $2.25
Cafe simple, con leche, con canela, con chocolate $3.00
Cafe simple, con leche, con leche             $2.50

=== Composicion dinamica en tiempo de ejecucion ===

Cafe simple, con leche, con canela, con chocolate $3.00

=== El patron Decorator dentro del JDK ===

BufferedReader(StringReader) -> java.io es el ejemplo clasico de Decorator
Collections.unmodifiableList(...) -> bloqueo la escritura con UnsupportedOperationException
Contenido de la lista decorada: [Component, Decorator, ConcreteDecorator]
```
## Referencia

Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
