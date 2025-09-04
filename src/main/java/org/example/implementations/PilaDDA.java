package org.example.implementations;

import org.example.interfaces.PilaTDA;

public class PilaDDA implements PilaTDA {

    private Nodo primero;

    @Override
    public void inicializarPila() {

        this.primero = null;

    }

    @Override
    public void apilar(int x) {

        Nodo aux = new Nodo();
        aux.info=x ;
        aux.sig=primero;
        primero=aux;

    }

    @Override
    public int tope() {
        return (primero.info);
    }

    @Override
    public void desapilar() {
        primero=primero.sig;

    }

    @Override
    public boolean pilaVacia() {
        return (primero==null);
    }
}
