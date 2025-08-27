import java.util.ArrayList;
import java.util.List;

public class Contenedor {
    private List<Articulo> articulos= new ArrayList<Articulo>();
    private List<Caja>cajas = new ArrayList<Caja>();

    public float pesoCajas(){
        int pesoCont=0;
        for(Caja c: cajas){
            pesoCont+=c.calcularPesoCaja();
        }
        return pesoCont;
    }

    public float pesoArticulos(){
        int pesoCont=0;
        for(Articulo a: articulos){
            pesoCont+=a.getpesoArticulo();
        }
        return pesoCont;
    }

    public float pesoContenedor(){
        return pesoArticulos()+pesoCajas();
    }
}
