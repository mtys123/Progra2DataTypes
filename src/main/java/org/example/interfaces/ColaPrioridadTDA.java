package org.example.interfaces;

public interface ColaPrioridadTDA {
    void incializarCola();
    void acolarPrioridad(int x, int prioridad);
    void desacolar();
    int primero();
    int prioridad();
    boolean colaVacia();

}
