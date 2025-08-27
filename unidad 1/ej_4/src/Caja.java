import java.util.ArrayList;
import java.util.List;

public class Caja {
    
    private List<Articulo> articulos = new ArrayList<Articulo>();


    public float calcularPesoCaja(){
        int pesofinal=0;
        for(Articulo a: articulos){
            pesofinal+=a.getpesoArticulo();
        }
        return pesofinal;
    }
}
