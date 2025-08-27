public class Multiplicacion extends Operacion{

    private Operacion izquierda;
    private Operacion derecha;

    public Multiplicacion(Operacion izquierda, Operacion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public double calcular(){
        return izquierda.calcular()*derecha.calcular();
    }
}
