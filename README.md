# Tercera práctica: montículo mínimo

Aylin Salazar Delgado  
SOFT-10 · Estructuras de Datos · C3-2026

Este proyecto es un montículo mínimo en Java. Los números se guardan en un `ArrayList` y el menor queda siempre en la cima. Desde el menú de consola se pueden insertar números, consultar o eliminar el mínimo y crear un montículo a partir de un arreglo.

Se permiten números repetidos y negativos. Si el montículo está vacío, el menú avisa antes de consultar o eliminar.

## Cómo ejecutarlo

Necesitás un JDK 8 o posterior. Descargá el repositorio y, desde la carpeta principal del proyecto, ejecutá:

```sh
javac -encoding UTF-8 -d out src/MinHeap.java src/Main.java
java -cp out Main
```

También podés abrir el proyecto en IntelliJ IDEA, seleccionar el JDK y ejecutar `Main.java`.

Los archivos Java están en la carpeta `src/`. El README y `Dijkstra.txt` quedan en la carpeta principal.

## Cómo funciona

`MinHeap.java` contiene la estructura y sus operaciones:

- `insertar()` agrega el número al final y lo mueve hacia arriba mientras sea menor que su padre.
- `eliminarMin()` devuelve y elimina la cima. Después coloca el último número en su lugar y lo ajusta hacia abajo, comparándolo con el hijo menor.
- `peek()` permite ver el mínimo sin sacarlo.
- `heapify()` reemplaza el contenido anterior por los valores de un arreglo y los acomoda para formar un montículo válido.

Los ajustes `upHeapify()` y `downHeapify()` son recursivos: después de cada intercambio vuelven a revisar si hace falta seguir moviendo el número.

El árbol se representa por índices. Para una posición `i`, el padre está en `(i - 1) / 2` y los hijos en `2i + 1` y `2i + 2`. La cima ocupa la posición `0`.

`Main.java` contiene el menú y la validación de los números que se ingresan. En `Dijkstra.txt` está la explicación de cómo se usan los montículos en el algoritmo de Dijkstra.

## Un ejemplo para probar

Elegí la opción 4 e ingresá cinco números: `9, 4, 7, 1, 4`. Al consultar el mínimo debería aparecer `1`. Si después los eliminás uno por uno, deberían salir así:

```text
1, 4, 4, 7, 9
```

La opción de ver el montículo muestra el arreglo por índices. No tiene que verse completamente ordenado: lo que se cumple es que cada padre sea menor o igual que sus hijos.
