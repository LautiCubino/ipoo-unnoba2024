public class Vehiculo implements Frecuencia{
    private int millas;
    private Date fechaUltimoViaje;
    private boolean dañado=false;
    
    public Vehiculo(int millas) {
        this.millas = millas;
    }

    public Vehiculo(int millas, Date fecha) {
        this.millas = millas;
        this.fechaUltimoViaje = fecha;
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
        if(dañado)throw new ExcepcionDaio(dañado);{
            throw new ExcepcionDanio(dañado);
        }        
        this.millas += millas;
        this.fechaUltimoViaje = fecha;
    }
}
