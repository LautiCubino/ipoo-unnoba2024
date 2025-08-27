public class ExcepcionDanio extends Exception {

    private int daño;

    public ExcepcionDanio(int daño) {
        super("el auto esta dañado");    
        this.dano = daño;
    }
}
