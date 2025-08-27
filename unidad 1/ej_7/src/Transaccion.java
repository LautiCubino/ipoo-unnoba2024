public abstract class Transaccion {

    private Banco banco;
    private double monto;
    

    public Transaccion(Banco banco, double monto){
        this.banco=banco;
        this.monto=monto;
        
    }

    public abstract double calcularTransaccion();
    public abstract double montoEnPesos();


    //GETTERS AND SETTERS
    public Banco getBanco() {
        return banco;
    }

    public double getMonto() {
        return monto;
    }
}
