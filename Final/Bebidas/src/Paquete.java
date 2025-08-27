import java.util.ArrayList;
import java.util.List;
public class Paquete implements Producto{
    private List<Producto> productos= new ArrayList<Producto>();

    public Paquete(List<Producto> productos) {
        this.productos = productos;
    }

    public int getStock(){
        for(Producto p:productos){
            if(p.getStock()>0){continue}
            else{return 0}
        }
        return 1;
    }

    public float getPecio(){
        float total=0;
        for(Producto p: productos){
            total+=p.getPecio();
        }
        return total;
    }

    public void agregarProducto(Producto producto){
        productos.add(producto);
    }


    public List<Producto> getProductos() {
        return productos;
    }
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}

