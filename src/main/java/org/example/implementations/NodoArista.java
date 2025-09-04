package org.example.implementations;

// package-private on purpose (no 'public') so it can live in the same package
class NodoArista {
    int etiqueta;          // peso
    NodoGrafo nodoDestino; // referencia al vértice destino
    NodoArista sigArista;  // siguiente arista en la lista de adyacencia
}

