
import java.util.ArrayList;

public class DataBag {

    private int maximo;
    private ArrayList<Objeto> coleccion = new ArrayList<Objeto>();
    private int capacidad;

    public DataBag(int maximo) {
        this.maximo = maximo;
        this.capacidad = 0;
    }

    public void add(Objeto unObjeto) throws Exception {
        if (capacidad >= maximo) {
            throw new Exception("No se puede agregar el objeto: capacidad máxima alcanzada");
        }
        coleccion.add(unObjeto);
        capacidad++;
    }

    public void remove(Objeto unObjeto) throws Exception {
        if (!coleccion.contains(unObjeto)) {
            throw new Exception("No se puede eliminar el objeto: objeto no encontrado en la colección");
        }
        coleccion.remove(unObjeto);
        capacidad--;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getMaximo() {
        return maximo;
    }
}
