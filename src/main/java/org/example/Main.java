package org.example;

import org.example.implementations.ABB;
import org.example.interfaces.ABBTDA;

public class Main {
    public static void main(String[] args) {


        ABBTDA arbol1 = new ABB();
        ABBTDA arbol2 = new ABB();


        arbol1.agregarElem(17);
        arbol1.agregarElem(12);
        arbol1.agregarElem(35);
        arbol1.agregarElem(1);
        arbol1.agregarElem(15);
        arbol1.agregarElem(22);
        arbol1.agregarElem(39);
        arbol1.agregarElem(-8);
        arbol1.agregarElem(3);
        arbol1.agregarElem(16);
        arbol1.agregarElem(27);
        arbol1.agregarElem(41);

        arbol2.agregarElem(20);
        arbol2.agregarElem(10);
        arbol2.agregarElem(35);
        arbol2.agregarElem(1);
        arbol2.agregarElem(18);
        arbol2.agregarElem(14);
        arbol2.agregarElem(12);
        arbol2.agregarElem(15);
        arbol2.agregarElem(26);
        arbol2.agregarElem(40);
        arbol2.agregarElem(23);
        arbol2.agregarElem(30);


        System.out.println(ImplementacionFinal1.contarNodos(arbol1,0));

        System.out.println(ImplementacionFinal1.contarNodos(arbol1,1));

        System.out.println(ImplementacionFinal1.contarNodos(arbol1,2));

        System.out.println(ImplementacionFinal1.contarNodos(arbol1,3));

        System.out.println(ImplementacionFinal1.contarNodos(arbol1,4));

        System.out.println(ImplementacionFinal1.contarNodos(arbol2,2));



    }
}
