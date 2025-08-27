import java.util.List;
import java.util.ArrayList;
public class Concecionaria{
    public List<Cliente>cliente=new ArrayList<Cliente>();
    public List<Auto>autos=new ArrayList<Auto>();
    public List<Venta>ventas=new ArrayList<Venta>();

    public Concecionaria(List<Venta>ventas,List<Cliente>cliente,List<Auto>autos){
        this.ventas=ventas;
        this.cliente=cliente;
        this.autos=autos;   
    }

    public float montoVenta(Venta venta){
        return venta.calcularVenta();
    }
    public float montoTotalVentas(){
        float total=0;
        for(Venta venta:ventas){
            total+=montoVenta(venta);
        }
        return total;
    }
    public float montoTotalCuotas(){
        float total=0;
        for(Venta venta:ventas){
            if(venta instanceof Coutas){
                total+=montoVenta(venta);
            }
        }
        return total;
    }
    public int canTotalVentas(){
        return ventas.size();
    }
    public float valorTodosAutos(){
        float total=0;
        for(Auto auto:autos){
            total+=auto.getValor();
        }
        return total;
    }


    public List<Auto> getAutos(){
        return autos;
    }
    public List<Cliente> getClientes(){
        return cliente;
    }

}