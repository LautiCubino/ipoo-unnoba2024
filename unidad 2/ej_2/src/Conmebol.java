import java.util.Vector;
public class Conmebol {
    private Vector<Estadio>estadios=new Vector<Estadio>();
    private Vector<Partido>partidos=new Vector<Partido>();







 //Agrega un partido a la colección de partidos que tiene el sistema.
/*a)*/public void agregarPartido(String local, String visita, Estadio estadio, int valorEntrada){
        partidos.add(new Partido(estadio, null, null, valorEntrada));
    };
     //Retorna el estadio con mayor capacidad de espectadores
/*b)*/ public Estadio estadioConMayorCapacidad(){
    Estadio maxEstadio = new Estadio(0);
    ;
    for(Estadio e: estadios){
        if(e.getCapacidad()>maxEstadio.getCapacidad())
        maxEstadio=e;
    }
    return maxEstadio;
};
//Retorna la suma de todos los espectadores de todos los partidos. Es decir, la suma de la capacidad de cada estadio de cada partido.
/*c)*/ public int cantidadTotalEspectadores(){
    int suma=0;
    for(Estadio e:estadios){
        suma+=e.getCapacidad();
    }
    return suma;
}; 
//Retorna la suma recaudada en el partido que se pasa como parámetro.
/*d)*/ public double montoRecaudado(Partido partido){
    return partido.totalRecaudado();
}; 
//Retorna la suma total recaudada por todos los partidos de la copa
/*e)*/ public double montoTotalRecaudado(){; 
    double total=0;
    for(Partido p:partidos){
        total+=p.totalRecaudado();
    }
    return total;
}

}
