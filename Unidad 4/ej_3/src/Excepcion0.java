public class Excepcion0 extends Exception{

    private int a;
    private int b;  

    public Excepcion0(int a, int b) {
        super("No se puede dividir por 0");
        this.a = a;
        this.b = b;
    }


    public int getA() {
        return a;
    }   

    public int getB() {        
        return b;
    }
}
