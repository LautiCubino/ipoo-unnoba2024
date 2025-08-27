public class ExcepcionError extends Exception {

    public int a,
    public int b;

    public ExcepcionError(int a, int b) {
        super("Error al dividir,"+a+"es 0 y no se puede dividr por ");
        this.a = a;
        this.b = b;
    }

}
