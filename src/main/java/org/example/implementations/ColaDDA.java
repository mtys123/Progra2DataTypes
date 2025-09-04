package org.example.implementations;

import org.example.interfaces.ColaTDA;

public class ColaDDA implements ColaTDA {

    private Nodo primero;
    private Nodo ultimo;


    @Override
    public void incicializarCola() {

        primero=null;
        ultimo=null;

    }

    @Override
    public void acolar(int x) {

        Nodo aux = new Nodo();
        aux.info=x;

        if (ultimo != null){
            aux.sig=ultimo;

        }
        ultimo=aux;

        if (primero==null){
            primero=ultimo;
        }

    }

    @Override
    public void desacolar() {
        primero=primero.sig;

        if (primero==null){
            ultimo=null;
        }

    }

    @Override
    public int primero() {
        return (primero.info);
    }

    @Override
    public boolean colaVacia() {
        return (ultimo==null);
    }
}
