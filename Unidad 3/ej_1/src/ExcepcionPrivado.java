public class ExcepcionPrivado extends Exception {
    private String estado;

    public ExcepcionPrivado(String estado) {    
        super("No se puede reproducir el video porque es " +estado);
        this.estado = estado;
    }

}
