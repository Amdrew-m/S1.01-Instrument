# s1.01-instruments.Instrument

## Descripcion

Proyecto desarrollado en Java para practicar programacion orientada a objetos mediante herencia, abstraccion y polimorfismo.

## Estructura del proyecto

- instruments.Instrument: clase abstracta padre.
- instruments.WindInstrument: instrumento de viento.
- instruments.StringInstrument: instrumento de cuerda.
- instruments.PercussionInstrument: instrumentos de percusion.
- instruments.Main: punto de entrada del programa.

## Conceptos trabajados

- Clases abstractas y herencia.
- Polimorfismo y sobrescritura de metodos.
- Constructores y super().
- Bloques de inicializacion estaticos y de instancia.
- Metodos estaticos.

## Bloques de inicializacion

### Bloque estatico

Pertenece a la clase y se ejecuta una sola vez cuando Java inicializa dicha clase. Puede activarse al crear la primera instancia o acceder a un miembro estatico.

### Bloque de instancia

Se ejecuta cada vez que se crea un objeto, antes del cuerpo del constructor de esa clase.

### Diferencia

El bloque estatico se ejecuta una vez por inicializacion de clase, mientras que el bloque de instancia se ejecuta cada vez que se crea un objeto.

## Comprobacion en consola

Se realizo una prueba sustituyendo temporalmente el bloque estatico por un bloque de instancia.

Al ejecutar el programa, el mensaje del bloque de instancia aparecio cuatro veces, una por cada instrumento creado.

Esto permite comprobar que el bloque de instancia se ejecuta por cada objeto, mientras que el bloque estatico se ejecuta una sola vez durante la inicializacion de la clase.