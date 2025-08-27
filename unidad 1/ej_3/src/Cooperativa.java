import java.util.ArrayList;
import java.util.List;
public class Cooperativa {
    
    private List<Colectivo>colectivos= new ArrayList<Colectivo>();
    private List<Chofer>choferes= new ArrayList<Chofer>();
    

    public void addChofer(Chofer chofer){
        choferes.add(chofer);
    }



    /*Devuelve el chofer de la cooperativa que pueda realizar el viaje
    para la cantidad de pasajeros solicitada y registra el kilometraje del viaje.*/    
    public Chofer realizarViaje(int cantPasajeros, int cantKmts) { 
    
        for(Colectivo cole : colectivos){
            if (cole.confirmar_Viaje(cantPasajeros, cantKmts)){
                return cole.getChofer();
            }
        }
        return null;

    }
    
    /*Devuelve el colectivo con mayor kilometraje acumulado.*/    
    public Colectivo mayorKilometro() {
        int kmactual=0;
        Colectivo cole=null;
        for(Colectivo c : colectivos);{
            if (c.kmTotales()> kmactual){
                kmactual=c.kmTotales();
                cole=c;
            }
        }
        return cole;
    }
}
