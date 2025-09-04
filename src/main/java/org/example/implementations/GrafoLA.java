package org.example.implementations;

import org.example.interfaces.ConjuntoTDA;
import org.example.interfaces.GrafoTDA;

public class GrafoLA implements GrafoTDA {

    private NodoGrafo origen;

    @Override
    public void inicializarGrafo() {
        origen = null;
    }

    @Override
    public void agregarVertice(int v) {
        // Inserta al inicio de la lista de vértices
        NodoGrafo aux = new NodoGrafo();
        aux.nodo = v;
        aux.arista = null;
        aux.sigNodo = origen;
        origen = aux;
    }

    @Override
    public void agregarArista(int v1, int v2, int peso) {
        NodoGrafo n1 = vert2Nodo(v1);
        NodoGrafo n2 = vert2Nodo(v2);
        if (n1 == null || n2 == null) {
            throw new IllegalArgumentException("Los vértices deben existir");
        }
        // Inserta al inicio de la lista de adyacentes de n1
        NodoArista aux = new NodoArista();
        aux.etiqueta = peso;
        aux.nodoDestino = n2;
        aux.sigArista = n1.arista;
        n1.arista = aux;
    }

    @Override
    public void eliminarVertice(int v) {
        if (origen == null) return;

        // Si el primer nodo es el que se elimina
        if (origen.nodo == v) {
            // Remover todas las aristas que apuntan a v en el resto
            NodoGrafo cursor = origen.sigNodo;
            while (cursor != null) {
                eliminarAristaNodo(cursor, v);
                cursor = cursor.sigNodo;
            }
            // Quitar el propio vértice
            origen = origen.sigNodo;
            return;
        }

        // Remover aristas hacia v y el propio nodo v si aparece más adelante
        NodoGrafo aux = origen;
        while (aux != null) {
            eliminarAristaNodo(aux, v);
            if (aux.sigNodo != null && aux.sigNodo.nodo == v) {
                aux.sigNodo = aux.sigNodo.sigNodo; // salta el nodo v
                break;
            }
            aux = aux.sigNodo;
        }
    }

    @Override
    public void eliminarArista(int v1, int v2) {
        NodoGrafo n1 = vert2Nodo(v1);
        if (n1 == null) return;
        eliminarAristaNodo(n1, v2);
    }

    @Override
    public boolean existeArista(int v1, int v2) {
        NodoGrafo n1 = vert2Nodo(v1);
        if (n1 == null) return false;
        NodoArista aux = n1.arista;
        while (aux != null && aux.nodoDestino.nodo != v2) {
            aux = aux.sigArista;
        }
        return aux != null;
    }

    @Override
    public int pesoArista(int v1, int v2) {
        NodoGrafo n1 = vert2Nodo(v1);
        if (n1 == null) throw new IllegalArgumentException("El vértice origen no existe");
        NodoArista aux = n1.arista;
        while (aux != null && aux.nodoDestino.nodo != v2) {
            aux = aux.sigArista;
        }
        if (aux == null) throw new IllegalArgumentException("La arista no existe");
        return aux.etiqueta;
    }

    @Override
    public ConjuntoTDA vertices() {
        // Si usás ConjuntoLD en tu proyecto, podés cambiar esta línea:
        ConjuntoTDA c = new ConjuntoDDA();
        c.inicializarConjunto();
        NodoGrafo aux = origen;
        while (aux != null) {
            c.agregar(aux.nodo);
            aux = aux.sigNodo;
        }
        return c;
    }

    // --- helpers ---

    private NodoGrafo vert2Nodo(int v) {
        NodoGrafo aux = origen;
        while (aux != null && aux.nodo != v) {
            aux = aux.sigNodo;
        }
        return aux;
    }

    private void eliminarAristaNodo(NodoGrafo nodo, int v) {
        NodoArista a = nodo.arista;
        if (a == null) return;

        // Si la primera arista va a v
        if (a.nodoDestino.nodo == v) {
            nodo.arista = a.sigArista;
            return;
        }

        // Buscar arista hacia v más adelante
        NodoArista prev = a;
        while (prev.sigArista != null && prev.sigArista.nodoDestino.nodo != v) {
            prev = prev.sigArista;
        }
        if (prev.sigArista != null) {
            prev.sigArista = prev.sigArista.sigArista;
        }
    }
}

