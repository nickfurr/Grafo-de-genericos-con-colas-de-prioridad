package co.edu.uniquindio.poo;

import co.edu.uniquindio.poo.grafo.Grafo;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        Grafo<Integer> grafo = new Grafo<>();

// Agregar nodos
grafo.agregarNodo(1);
grafo.agregarNodo(2);
grafo.agregarNodo(3);
grafo.agregarNodo(4);
grafo.agregarNodo(5);
grafo.agregarNodo(6);

// Agregar aristas (origen, destino, peso)
grafo.agregarRelacion(1, 2, 7.0);
grafo.agregarRelacion(1, 3, 9.0);
grafo.agregarRelacion(1, 6, 14.0);

grafo.agregarRelacion(2, 3, 10.0);
grafo.agregarRelacion(2, 4, 15.0);

grafo.agregarRelacion(3, 4, 11.0);
grafo.agregarRelacion(3, 6, 2.0);

grafo.agregarRelacion(4, 5, 6.0);

grafo.agregarRelacion(5, 6, 9.0);


        grafo.imprimirAristasGrafo();
        grafo.encontrarCaminoCortoWarshall();
        grafo.imprimirWarshall();
    }
}
