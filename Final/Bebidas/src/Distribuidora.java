import java.util.ArrayList;
import java.util.List;
public class Distribuidora {
    private List<Producto>articulos= new ArrayList<Producto>();


    public Distribuidora(List<Producto>articulos){
        this.articulos=articulos;
    }

    public float precio(Producto p){
        return p.getPrecio()
    }

    public boolean disponible(Producto p){
        if(p.getStock > 0){return true}
        else{return false} 
    }

    public List<Producto> getArticulos() {
        return articulos;
    }
    public void setArticulos(List<Producto> articulos) {
        this.articulos = articulos;
    }
}
