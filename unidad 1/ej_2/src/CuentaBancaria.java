import java.util.ArrayList;
import java.util.List;
    public abstract class CuentaBancaria  {

    private int saldo;
    private Persona persona;
    private List<Transaccion>transacciones= new ArrayList<Transaccion>();
    private static final String DEPOSITO= "Deposito";
    private static final String EXTRACCION= "Extraccion";    
    
    public abstract int limite();


    public void extraccion(int n){
        if (saldo-n>= limite())
            saldo-=n;
            addTransaccion(new Transaccion(n, EXTRACCION));
    }



    public void realizarDeposito(int n ){
        saldo+=n;
        addTransaccion(new Transaccion(n, DEPOSITO));
    }
  
    private void addTransaccion(Transaccion t) {
		transacciones.add(t);
    }

    

    public int getSaldo() {
        return saldo;
    }
    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
    public Persona getTitular() {
        return persona;
    }
    public void setTitular(Persona t) {
        this.persona = t;
    }
}
