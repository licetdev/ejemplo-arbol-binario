
package ec.edu.espoch.ejemploarbolbinario;


public class ArbolGeneral<L> {
    
    public Nodo<L> raiz;

    public ArbolGeneral() {
        this.raiz = null;
    }

    public Nodo<L> getRaiz() {
        return raiz;
    }

    public void insertar(L valor){
        raiz = insertarRec(raiz, valor);
    }
    
    public Nodo<L> insertarRec(Nodo<L> actual, L valor){
        if(actual == null) return new Nodo<>(valor);
        
        if(valor.equals(actual.valor)){
            actual.izquierdo = insertarRec(actual.izquierdo, valor);}
        else {
            actual.derecho =  insertarRec(actual.derecho, valor);
         }
        return actual;
    }
    
    public void mostrar(){
        mostrar(raiz);
    }
    //Mètodo de bùsqueda Preorden
    public void mostrar(Nodo<L> actual){
        if(actual == null) return;
        System.out.println(actual.valor);
        mostrar(actual.izquierdo);
        mostrar(actual.derecho);
      
    }
    
}
