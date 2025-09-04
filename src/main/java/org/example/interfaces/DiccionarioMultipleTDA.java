package org.example.interfaces;

public interface DiccionarioMultipleTDA {
    void inicializarDiccionario();
    // siempre que el diccionario esté inicializado

    void agregar(int clave, int valor);
    // siempre que el diccionario esté inicializado

    void eliminar(int clave);
    // siempre que el diccionario esté inicializado

    void eliminarValor(int clave, int valor);
    // siempre que el diccionario esté inicializado

    ConjuntoTDA recuperar(int clave);
    // siempre que el diccionario esté inicializado

    ConjuntoTDA claves();
    // siempre que el diccionario esté inicializado
}

