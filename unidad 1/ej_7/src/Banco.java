
import java.util.Vector;
public class Banco {
 
    private String nombre;
    private Vector<Transaccion>transacciones=new Vector<Transaccion>();

    //CONSTRUCTOR
    public Banco(String nombre){
        this.nombre=nombre;
    }
                               
    //Agrega una transacción con todos los datos al sistema
    public void agregarTransaccion(Transaccion unaTransaccion){
        transacciones.add(unaTransaccion);
    }
    //Retorna el número total de transacciones del banco
    public int cantidadTotalDeTransacciones(){
        return transacciones.size();
    }
    /*Retorna el valor (en Pesos) del impuesto que debe cobrar. Por
    ejemplo: Supongamos que se trata de una transacción en dólares de
    100USD. El impuesto a cobrar sería de: (100 * 923.70) * (0.07) =
    6465.9*/
    public double impuestoACobrarDe(Transaccion unaTransaccion){
        return unaTransaccion.calcularTransaccion();
    }
    // Retorna la suma de todos los impuestos a cobrar en pesos.
    public int impuestosACobrar(){
        int total=0;
        for(Transaccion t:transacciones){
            total+=t.calcularTransaccion();
        }
        return total;
    }
    // Retorna la suma en pesos de todas transacciones realizadas.
    public double montoTotalDeTransacciones(){
        double total=0;
        for(Transaccion t: transacciones){
            total+=t.montoEnPesos();
        }
        return total;
    }

    //GETTERS AND SETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
