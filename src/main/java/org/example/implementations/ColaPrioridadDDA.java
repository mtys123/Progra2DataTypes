package org.example.implementations;

import org.example.interfaces.ColaPrioridadTDA;

public class ColaPrioridadDDA implements ColaPrioridadTDA {

    NodoPrioridad mayorPrioridad;


    @Override
    public void incializarCola() {

        mayorPrioridad=null;

    }

    @Override
    public void acolarPrioridad(int x, int prioridad) {

        NodoPrioridad nuevo = new NodoPrioridad();

        nuevo.info=x;
        nuevo.prioridad=prioridad;

        if (mayorPrioridad==null || prioridad > mayorPrioridad.prioridad) {

            nuevo.sig = mayorPrioridad;
            mayorPrioridad = nuevo;

        }else {

            NodoPrioridad aux = mayorPrioridad;

            while (aux.sig!=null && aux.sig.prioridad>=prioridad){
                aux= aux.sig;
            }

            nuevo.sig = aux.sig;
            aux.sig = nuevo;
        }

    }

    @Override
    public void desacolar() {

        mayorPrioridad = mayorPrioridad.sig;

    }

    @Override
    public int primero() {
        return (mayorPrioridad.info);
    }

    @Override
    public int prioridad() {
        return (mayorPrioridad.prioridad);
    }

    @Override
    public boolean colaVacia() {
        return (mayorPrioridad==null);
    }
}
