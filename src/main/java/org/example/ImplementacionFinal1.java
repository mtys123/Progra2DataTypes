package org.example;

import org.example.implementations.ConjuntoDDA;
import org.example.interfaces.ABBTDA;
import org.example.interfaces.ConjuntoTDA;
import org.example.interfaces.GrafoTDA;

public final class ImplementacionFinal1 {

    public static void preorden(ABBTDA a) {
        if (!a.arbolVacio()) {
            System.out.println(a.raiz());
            preorden(a.hijoIzq());
            preorden(a.hijoDer());
        }
    }

    public static void inorden(ABBTDA a) {
        if (!a.arbolVacio()) {
            inorden(a.hijoIzq());
            System.out.println(a.raiz());
            inorden(a.hijoDer());
        }
    }



    public static void postorden(ABBTDA a) {
        if (!a.arbolVacio()) {
            postorden(a.hijoIzq());
            postorden(a.hijoDer());
            System.out.println(a.raiz());
        }
    }




    public static int calcularProfundiad (ABBTDA a, int x){
        if (a.arbolVacio()){
            return 0;
        }else if (a.raiz()==x){
            return 0;
        }else if (a.raiz()<x){
            return (1+calcularProfundiad(a.hijoDer(), x));
        }else {
            return (1+calcularProfundiad(a.hijoDer(), x));
        }
    }

    public static boolean existe(ABBTDA a, int x){
        if (a.arbolVacio()){
            return false;
        }else if (a.raiz()==x){
            return true;
        }else if (a.raiz()>x){
            return existe(a.hijoIzq(),x);

        }else {
            return existe(a.hijoDer(),x);
        }
    }
    public static boolean esPar(int x){

        return (x%2==0);
    }

    public static int cantidadElementosPares (ABBTDA a){
        if (a.arbolVacio()){
            return 0;
        }else if (esPar(a.raiz())){
            return (1+cantidadElementosPares(a.hijoIzq())+cantidadElementosPares(a.hijoDer()));
        }else {
            return (cantidadElementosPares(a.hijoIzq())+cantidadElementosPares(a.hijoDer()));
        }

    }

    public static ConjuntoTDA nodosPares(ABBTDA a){

        ConjuntoTDA r = new ConjuntoDDA();
        r.inicializarConjunto();

        if (!a.arbolVacio()){
            if (esPar(a.raiz())){
                r.agregar(a.raiz());
            }

            ConjuntoTDA ri = nodosPares(a.hijoIzq());
            ConjuntoTDA rd = nodosPares(a.hijoDer());

            while (!ri.conjuntoVacio()){
                int n = ri.elegir();
                r.agregar(n);
                ri.sacar(n);
            }
            while (!rd.conjuntoVacio()){
                int n = rd.elegir();
                r.agregar(n);
                rd.sacar(n);

            }

        }
        return r;

    }

    public static void imprimirConjunto (ConjuntoTDA a){
        ConjuntoTDA p = a;
        while (!p.conjuntoVacio()){
            int n = p.elegir();
            System.out.println(n);
            p.sacar(n);
        }
    }


    public static int contarNodos (ABBTDA a, int l){
        int i = 0;
        int d = 0;

        if (a.arbolVacio()){
            return 0;
        }else if (l==0){
            return 1;
        }else {
            i = contarNodos(a.hijoIzq(), l-1);
            d = contarNodos(a.hijoDer(), l-1);
        }
        return (i+d);
        
    }

    public static ConjuntoTDA encontrarSegundoVecindario (GrafoTDA g, int aristaInicial, int maxAristas){
        ConjuntoTDA vecindario1 = new ConjuntoDDA();
        ConjuntoTDA vecindario2 = new ConjuntoDDA();
        for (int i=0; i<=maxAristas; i++ ){
            if(g.existeArista(aristaInicial,i)){
                vecindario1.agregar(i);
            }
        }// O(n)

        while (!vecindario1.conjuntoVacio()){
            int a = vecindario1.elegir();

            for (int i=0; i<=maxAristas; i++ ){
                if(g.existeArista(a,i)){
                    vecindario2.agregar(i);
                }
            }
            vecindario1.sacar(a);

        }

        return vecindario2;

    }





}
