import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/** Montículo mínimo de enteros. Permite valores negativos y repetidos. */
public class MinHeap {
    private ArrayList<Integer> monticulo = new ArrayList<>();

    public void insertar(int valor) {
        monticulo.add(valor);
        upHeapify(monticulo.size() - 1);
    }

    /** Retorna y elimina el menor; falla si la estructura está vacía. */
    public int eliminarMin() {
        int minimo = peek();
        int ultimo = monticulo.remove(monticulo.size() - 1);
        if (!monticulo.isEmpty()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return minimo;
    }

    public int peek() {
        if (monticulo.isEmpty()) {
            throw new NoSuchElementException("El montículo está vacío.");
        }
        return monticulo.get(0);
    }

    /** Reemplaza el contenido por una copia del arreglo y lo organiza en O(n). */
    public void heapify(int[] valores) {
        Objects.requireNonNull(valores, "El arreglo no puede ser nulo.");
        ArrayList<Integer> nuevo = new ArrayList<>(valores.length);
        for (int valor : valores) {
            nuevo.add(valor);
        }
        monticulo = nuevo;
        // Las hojas ya cumplen la propiedad. Se ajustan los padres desde abajo.
        for (int i = monticulo.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void upHeapify(int indice) {
        if (indice == 0) {
            return;
        }
        int padre = (indice - 1) / 2;
        if (monticulo.get(indice) < monticulo.get(padre)) {
            intercambiar(indice, padre);
            upHeapify(padre);
        }
    }

    private void downHeapify(int indice) {
        // Si no hay hijo izquierdo, el nodo es una hoja.
        if (indice >= monticulo.size() / 2) {
            return;
        }
        int izquierdo = 2 * indice + 1;
        int derecho = 2 * indice + 2;
        int menor = izquierdo;
        if (derecho < monticulo.size()
                && monticulo.get(derecho) < monticulo.get(izquierdo)) {
            menor = derecho;
        }
        if (monticulo.get(menor) < monticulo.get(indice)) {
            intercambiar(indice, menor);
            downHeapify(menor);
        }
    }

    private void intercambiar(int primero, int segundo) {
        int temporal = monticulo.get(primero);
        monticulo.set(primero, monticulo.get(segundo));
        monticulo.set(segundo, temporal);
    }

    /** Devuelve una copia para evitar cambios externos en la estructura. */
    public List<Integer> getMonticulo() {
        return new ArrayList<>(monticulo);
    }
}
