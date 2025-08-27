public class Internacional extends Transaccion {

    private static final double impuesto=1.07;
    private Moneda moneda;
    private double monto;


    public Internacional(Banco banco, double monto){
        super(banco,monto);
    }

    public double montoEnPesos(){
        return monto*moneda.getMoneda();
    }

    public double calcularTransaccion(){       
        return (monto*moneda.getMoneda())*impuesto;
    }


    //GETTERS AND SETTERS
    public Moneda getMoneda() {
        return moneda;
    }
    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }
    
}
