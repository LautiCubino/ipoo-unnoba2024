public class Contado extends Venta{
    private float recargo=1.1f;

    public Contado(Cliente cliente, Auto auto, floar recargo, int cantCuotas) {
        super(cliente, auto);
        this.recargo = recargo;
        this.cantCuotas = 0;
    }
    
    public float calcularVenta(){
        return Auto.getValor()*recargo;
    }

    public float getRecargo() {
        return recargo;
    }
    public void setRecargo(float recargo) {
        this.recargo = recargo;
    }
}

