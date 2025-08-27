import java.sql.Date;

public class Pasajero implements Frecuencia{

    private int millas;
    private Date fechaUltimoViaje;

    public Pasajero(int millas) {
        this.millas = millas;
    }    

    @Override   
    public int millas() {
        return millas;
    }   

    @Override   
    public Date ultimoViaje() {
        return fechaUltimoViaje;
    }   

    public void viajar(int millas, Date fecha) {
        this.millas += millas;
        this.fechaUltimoViaje = fecha;
    }
    
}
