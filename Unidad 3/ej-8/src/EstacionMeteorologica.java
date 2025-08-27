import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {

    private ArrayList<Clima> historialClimas;
    private Sting cuidad;
    private Clima climaActual;


    public EstacionMeteorologica(String ciudad) {
        this.ciudad = ciudad;
        this.historialClimas = new ArrayList<>();
    }

    //El cual retorna el clima actual
    public Clima climaActual(){
        return climaActual;
    }
    //Agrega unClima al historial
    public void agregarClima(Clima unClima){
        historialClimas.add(unClima);
    } 
    //Elimina unClima del historial
    public void eliminarClima(Clima unClima){
        historialClimas.remove(unClima);
    }
    //Retorna todos los climas del historial
    public List<Clima> getClimas(){
        return historialClimas;
    }
    //Ordena el historial por temperatura. Sin tener en cuenta la escala. Solo se ordena por el valor de la temperatura.
    public void ordenarClimaTemperatura(){
        //es con el sort y el comparing
    }






}
