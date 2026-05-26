Sistema de Reservas de Cine

Aplicación desarrollada en Java para gestionar la reserva de asientos en una sala de cine mediante consola.

El sistema permite visualizar la disponibilidad de asientos, reservar puestos específicos y validar entradas incorrectas.

Funcionalidades

- Visualización de asientos disponibles y ocupados
- Reserva de asientos
- Validación de posiciones inválidas
- Control de ocupación
- Menú interactivo por consola


Tecnologías utilizadas

- Java
- Matrices bidimensionales
- Scanner
- Estructuras de control
- Programación procedural



Estructura del proyecto

```text
Cine.java
```

---

Funcionamiento del sistema

La sala de cine está representada mediante una matriz de **5 filas x 5 asientos**.

Estados:

- `[ ]` → Asiento disponible
- `[X]` → Asiento ocupado



Opciones del menú

1. Ver asientos
Muestra el estado actual de la sala.

2. Reservar asiento
Permite seleccionar fila y asiento.

3. Salir
Finaliza la ejecución del programa.


Cómo ejecutar

Compilar

```bash
javac Cine.java
```

Ejecutar

```bash
java Cine
```


Conceptos aplicados

Durante este proyecto se trabajó con:

- Uso de matrices bidimensionales
- Validación de entradas
- Manejo de estados booleanos
- Interacción por consola
- Diseño de lógica para reservas


Ejemplo de uso

```text
1. Ver asientos
2. Reservar
3. Salir
```

Ejemplo de reserva:

```text
Fila: 2
Asiento: 4
Asiento reservado
```

Objetivo del proyecto

Fortalecer habilidades en Java mediante la implementación de un sistema práctico de gestión de reservas.

aprendizajes obtenidos

- Representación de datos en matrices
- Control de disponibilidad
- Diseño de menús interactivos
- Validación de entradas del usuario

Autor
Nicolas  
