
import javax.swing.JOptionPane;

/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */

public class ArbolBinario {//aqui es donde van los metodos a usar 

    NodoArbol raiz;//nuevo puntero, aqui arranca el arbol 

    //-----------------------------------------------------------------------------------
    //CONSTRUCTOR 
    public ArbolBinario() {
        raiz = null;//inicia la raiz en nulo
    }

    //-----------------------------------------------------------------------------------
    //METODO BUSCAR UN NODO POR SU ID
    public NodoArbol buscar(int id) {
        return buscarNodoID(raiz, id);
    }

    //-----------------------------------------------------------------------------------
    // Método auxiliar para buscar un nodo recursivamente
    private NodoArbol buscarNodoID(NodoArbol nodo, int id) {
        if (nodo == null || nodo.ID == id) {//SI EL NODO ES NULO O EL ID ES IGUAL AL ID QUE INGRESE
            return nodo;//RETORNA ESE NODO
        }

        //BUSQUEDAS EN NODOS IZQUIERDOS Y DERECHOS PARA REVISAR 
        // Si el ID buscado es menor que el ID del nodo actual, buscar en el subárbol izquierdo
        if (id < nodo.ID) {
            return buscarNodoID(nodo.hijoIzquierdo, id);

        } // Si el ID buscado es mayor que el ID del nodo actual, buscar en el subárbol derecho
        else {
            return buscarNodoID(nodo.hijoDerecho, id);
        }
    }

    //----------------------------------------------------------------------------------
    //METODO INSERTAR UN NODO AL ARBOL 
    public void agregarNodo(int id, String marca, int anioCreacion, String SO) {//parametros que se ocupan

        NodoArbol nuevo = new NodoArbol(id, marca, anioCreacion, SO);//crea aqui el nuevo nodo con los datos

        if (raiz == null) {
            raiz = nuevo;//si la raiz es nula entonces ahora la raiz sera el nuevo nodo

        } else {//si la raiz NO es nula entonces 

            NodoArbol auxiliar = raiz;
            NodoArbol padre;//solo es padre si tiene hijos sino no 

            while (true) {
                padre = auxiliar;

                //SI ID ES MENOR AL AUXILIAR DE ID (HIJOS IZQUIERDOS)
                if (id < auxiliar.ID) {//si el dato es menor al auxiliar entonces se ira a la izquierda
                    auxiliar = auxiliar.hijoIzquierdo;//apunta al izquierdo

                    if (auxiliar == null) {//si auxiliar es null es porque ya llego al final, ahi se inserta o busca un lugar nulo 
                        padre.hijoIzquierdo = nuevo;
                        return;//finaliza la ejecucion del metodo 
                    }

                    //SI D ES MAYOR AL AUXILIAR DE DATO (HIJOS DERECHOS)
                } else {
                    auxiliar = auxiliar.hijoDerecho;//si es mayor se va al lado derecho

                    if (auxiliar == null) {//Si es null es porque ya encontro un lugar vacio para insertarse
                        padre.hijoDerecho = nuevo;
                        return;//finaliza la ejecucion del metodo 
                    }

                }

            }

        }

    }

    //----------------------------------------------------------------------------------
    public NodoArbol BuscarNodo(int id) {

        // Verificar si el árbol está vacío
        if (raiz == null) {
            return null; // Si el árbol está vacío, no se puede encontrar ningún nodo
        }

        NodoArbol aux = raiz;//apuntamos un nodo auxiliar a la raiz
        while (aux.ID != id) {//si el dato auxiliar es diferente al id que andamos buscando entoncesbuscara que...

            if (id < aux.ID) {//si el nodo auxiliar es menor al id que buscamos se va por el lado hijo izquierdo
                aux = aux.hijoIzquierdo;

            } else {
                aux = aux.hijoDerecho;//sino, si el nodo auxiliar es mayor al id que buscamos, se va por el lado hijo derecho
            }
            if (aux == null) {//quiere decir que llego al final y jamas lo encontro 
                return null;//no retorna nada
            }

        }
        return aux;//si retorna auxiliar es porque si encontro algo 
    }

    //----------------------------------------------------------------------------------
    //METODO ELIMINAR NODOS 
    public boolean eliminar(int id) {
        NodoArbol auxiliar = raiz;
        NodoArbol padre = raiz;
        boolean esHijoIzq = true;

        while (auxiliar.ID != id) {
            padre = auxiliar;

            if (id < auxiliar.ID) {
                //si id es menor al ID se ira por el lado izquierdo
                esHijoIzq = true;
                auxiliar = auxiliar.hijoIzquierdo;

            } else {//sino id es mayor al ID se ira por el lado derecho
                esHijoIzq = false;
                auxiliar = auxiliar.hijoDerecho;
            }
            if (auxiliar == null) {//si es nulo es porque no lo encontro al nodo
                return false;
            }

        }///FIN DEL WHILE
        //----------------------------------------------------------------------------------
        //TERCERA CONDICION DEL METODO ELIMINAR * SI EL NODO TIENE 2 SUB ARBOL HIJO *
        //no debe de permitir eliminar el nodo si tiene 2 subarbol hijos, por eso returna false
        if (auxiliar.hijoIzquierdo != null && auxiliar.hijoDerecho != null) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar el nodo porque tiene dos hijos.");
   
            // Si tiene dos hijos, no se puede eliminar directamente
            // Retorna false indicando que NO se puede eliminar el nodo
            return false;
        }
        //----------------------------------------------------------------------------------
        //PRIMERA CONDICION DEL METODO ELIMINAR * NODO HOJA *
        //(si es nodo hoja, se elimina y puntero de su padre se hace null)
        
        if (auxiliar.hijoIzquierdo == null && auxiliar.hijoDerecho == null){//sera un nodo HOJA
            
        if (auxiliar == raiz){//si auxiliar es igual a raiz, se encuentra al unico nodo que tienen
        raiz= null;
        
        }else if (esHijoIzq){
        padre.hijoIzquierdo = null;
        
        }else {
        padre.hijoDerecho = null;
        }
        //----------------------------------------------------------------------------------
        //SEGUNDA CONDICION DEL METODO ELIMINAR * SI EL NODO TIENE 1 SUB ARBOL HIJO *
        //primero revisa el lado izquierdo y luego el lado derecho, ahi lo separe con los cometarios 
   
        }else if(auxiliar.hijoDerecho == null){
        //LADO IZQUIERDO 
        if (auxiliar == raiz){
        raiz= auxiliar.hijoIzquierdo;
        
        }else if (esHijoIzq){
        padre.hijoIzquierdo = auxiliar.hijoIzquierdo;
        
        }else {
        padre.hijoDerecho = auxiliar.hijoIzquierdo;
        }
        //LADO DERECHO
        }else if(auxiliar.hijoIzquierdo==null){
        if (auxiliar == raiz){
        raiz= auxiliar.hijoDerecho;
        
        }else if (esHijoIzq){
        padre.hijoIzquierdo = auxiliar.hijoDerecho;
        
        }else {
        padre.hijoDerecho = auxiliar.hijoIzquierdo;
        }
        
        
        }else{//BUSCARA EL NODO REMPLAZO (Puede ser el remplazo de la raiz, o del lado izquierdo o del lado derecho)
            NodoArbol reemplazo = obtenerNodoReemplazo(auxiliar);
            
            if(auxiliar == raiz){
            raiz = reemplazo;
            
            }else if(esHijoIzq){
            padre.hijoIzquierdo = reemplazo;
            
            }else{
            padre.hijoDerecho = reemplazo;
            }
            reemplazo.hijoIzquierdo = auxiliar.hijoIzquierdo;
            

        }
            return true;//QUIERE DECIR QUE SI LO ENCONTRO EL NODO QUE SE DESEA ELIMINAR 
    }

    //----------------------------------------------------------------------------------
    //METODO PARA DEVOLVER EL NODO REEMPLAZO (EL QUE REMPLAZA AL QUE SE VA A ELIMINAR)
    public NodoArbol obtenerNodoReemplazo (NodoArbol nodoReemp){
    //SE CREAN 3 PUNTEROS 
    NodoArbol reemplazarPadre = nodoReemp;
    NodoArbol reemplazo = nodoReemp;
    NodoArbol auxiliar = nodoReemp.hijoDerecho;
    
    //se empieza a recorrer el arbol para saber cual es el nodo a remplazar por el eliminado
    while (auxiliar !=null){
    reemplazarPadre = reemplazo;
    reemplazo = auxiliar;
    auxiliar = auxiliar.hijoIzquierdo;
    
    }//fin while 
    if(reemplazo != nodoReemp.hijoDerecho){
    reemplazarPadre.hijoIzquierdo = reemplazo.hijoDerecho;
    reemplazo.hijoDerecho = nodoReemp.hijoDerecho;
    
    }//fin if 
    
    
    // Mostrar el nodo de reemplazo en la interfaz
    JOptionPane.showMessageDialog(null, "El nodo reemplazo es: " + reemplazo.toString());
    //retorna el remplazo 
    return reemplazo;
    
    }
}
