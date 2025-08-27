import java.util.ArrayList;
import java.util.List;

public class Empresa {
 
    private List<Contenedor>contenedores = new ArrayList<Contenedor>();

    /* Retorna el peso del artículo. */
    public float pesoArticulo(Articulo unArticulo){
        return unArticulo.getpesoArticulo();
    }
    /* Retorna el peso del contenedor. Sumando las cajas y los productos
    simples. */
    public float pesoContenedor(Contenedor unContenedor){
        return unContenedor.pesoContenedor();
    }
    /* Retorna la suma de todos los contenedores. */
    public float pesoContenedores(){
        int sumaCont=0;
        for(Contenedor c: contenedores){
            sumaCont+=c.pesoContenedor();
        }
        return sumaCont;
    }
    /* Retorna el valor de todos los artículos del contenedor. */
    public float valorDeLosArticulos(Contenedor unContenedor){
        return unContenedor.pesoArticulos();
    }
    /* Retorna la suma de todos los valores de los contenedores */
    public float valorDeTodosLosArticulo(){
        int valor_art=0;
        for(Contenedor c: contenedores){
            valor_art+=valorDeLosArticulos(c);
        }
        return valor_art;
    }  
}
