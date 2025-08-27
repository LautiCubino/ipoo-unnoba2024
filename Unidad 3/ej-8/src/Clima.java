public class Clima {
    private double temperatura;
    private double humedad;
    private String descripcion;

    public Clima(double temperatura, double humedad, String descripcion){
        this.descripcion=descripcion;
        this.humedad=humedad;
        this.temperatura=temperatura;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public double getHumedad() {
        return humedad;
    }
    public double getTemperatura() {
        return temperatura;
    }
}
