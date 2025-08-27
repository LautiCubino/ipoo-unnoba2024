public class Coutas extends Venta{
    private float recargo=1.03f;
    

    public Contado(Cliente cliente, Auto auto, floar recargo, int cantCuotas) {
        super(cliente, auto);
        this.recargo = recargo;
        this.cantCuotas = cantCuotas;
    }
    
    public float calcularVenta(){
        return (Auto.getValor()*recargo)*getCantCuotas();
    }

    public float getRecargo() {
        return recargo;
    }
    public void setRecargo(float recargo) {
        this.recargo = recargo;
    }
}