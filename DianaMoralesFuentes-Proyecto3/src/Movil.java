/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
public class Movil {

    private int id;
    private String marca;
    private int anioCreacion;
    private String SO;

    //-----------------------------------------------------------------------------------
    //CONSTRUCTOR DEL MOVIL
    public Movil(int id, String marca, int anioCreacion, String SO) {
        this.id = id;
        this.marca = marca;
        this.anioCreacion = anioCreacion;
        this.SO = SO;

    }
    //-----------------------------------------------------------------------------------
    //GETTERS (MOSTRARAN EL VALOR)

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnioCreacion() {
        return anioCreacion;
    }

    public String getSO() {
        return SO;
    }

    //-----------------------------------------------------------------------------------
    //SETTERS (ASIGNAN EL VALOR)
    public void setId(int id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAnioCreacion(int anioCreacion) {
        this.anioCreacion = anioCreacion;
    }

    public void setSO(String SO) {
        this.SO = SO;
    }
}
