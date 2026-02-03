/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
public class NodoArbol {
    //Definir los atributos es importante por cada nodo que se va a crear asi como los punteros derecho o izquierdo

    int ID;
    String marca;
    int anioCreacion;
    String SO;
    NodoArbol hijoIzquierdo, hijoDerecho;

    //-----------------------------------------------------------------------------------
    //CONSTRUCTOR 
    public NodoArbol(int id, String marca, int anioCreacion, String SO) {
        this.ID = id;
        this.marca = marca;
        this.anioCreacion = anioCreacion;
        this.SO = SO;
        this.hijoIzquierdo = null;//inserta los nodos menores a la raiz
        this.hijoDerecho = null;//inserta los nodos mayores a la raiz 
    }
@Override
public String toString() {
    return "ID: " + ID + ", Marca: " + marca;
}
}
