package org.example.implementations;

import org.example.interfaces.ConjuntoTDA;

public class ConjuntoDDA implements ConjuntoTDA {

    Nodo c;

    @Override
    public void inicializarConjunto() {

        c=null;

    }

    @Override
    public void agregar(int x) {

        if (!this.pertenece(x)){

            Nodo aux = new Nodo();
            aux.info = x;
            aux.sig = c;
            c = aux;

        }

    }

    @Override
    public void sacar(int x) {

        if (c!=null){
            if (c.info==x){
                c = c.sig;
            }else {
                Nodo aux = c;
                while ((aux.sig!=null) && (aux.sig.info!=x)){
                    aux = aux.sig;
                }
                if (aux.sig!=null){
                    aux.sig = aux.sig.sig;
                }



            }
        }

    }

    @Override
    public int elegir() {
        return (c.info);
    }

    @Override
    public boolean conjuntoVacio() {
        return (c==null);
    }

    @Override
    public boolean pertenece(int x) {

        Nodo aux = c;
        while ((aux!=null) && (aux.info!=x)){

            aux=aux.sig;

        }

        return (aux!=null);
    }
}
