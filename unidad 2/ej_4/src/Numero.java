public class Numero extends Operacion {
    private int valor;

    public Numero(int valor) {
        this.valor = valor;
    }

    public double calcular() {
        return valor;
    }
}
