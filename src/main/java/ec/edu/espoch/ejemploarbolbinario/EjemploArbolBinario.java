

package ec.edu.espoch.ejemploarbolbinario;


public class EjemploArbolBinario {

    public static void main(String[] args) {
        // Nodo<Integer> nodo = new Nodo<>(5);
        ArbolGeneral<Integer> arbol = new ArbolGeneral<>();
        
        //Inserciòn de valores
        arbol.insertar(2);
        arbol.insertar(5);
        arbol.insertar(15);
        arbol.insertar(3);
        
        //Mostar valores
        arbol.mostrar();
        //System.out.println(arbol.toString());
    }
}
