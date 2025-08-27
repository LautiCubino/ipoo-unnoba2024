public class Nacional extends Transaccion {
    
    private static final double impuesto=1.03;
    private double monto;
    

    //CONSTRUCTOR
    public Nacional(Banco banco, double monto){
        super(banco,monto);
    }   


    public double montoEnPesos(){
        return monto;
    }
    
    public double calcularTransaccion(){
        double valor=monto*impuesto;
        return valor;
    }


   
}
