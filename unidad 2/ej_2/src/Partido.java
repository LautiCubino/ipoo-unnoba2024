public class Partido {

    private Estadio estadio;
    private String local;
    private String visitante;
    private double valorEntrada;

    //CONSTRUCTOR
    public Partido(Estadio estadio, String local, String visitante,double valorEntrada){
        this.estadio=estadio;
        this.local=local;
        this.visitante=visitante;
        this.valorEntrada= valorEntrada;
    }

    public double totalRecaudado(){
        return estadio.getCapacidad()*valorEntrada;
    }

    //GETTER AND SETTER
    public String getLocal() {
        return local;
    }
    public void setLocal(String local) {
        this.local = local;
    }
    public String getVisitante() {
        return visitante;
    }
    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }
    public Estadio getEstadio() {
        return estadio;
    }
    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }   
    public double getValorEntrada() {
        return valorEntrada;
    }
    public void setValorEntrada(double valorEntrada) {
        this.valorEntrada = valorEntrada;
    }
}
