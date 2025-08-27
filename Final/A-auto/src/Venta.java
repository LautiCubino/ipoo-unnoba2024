public abstract class Venta{
    public Cliente cliente;
    public Auto auto;
    public float recargo;
    private int cantCuotas;

    public Venta(Cliente cliente, Auto auto, float recargo, int cantCuotas) {
        this.cliente = cliente;
        this.auto = auto;
        this.recargo = recargo;
        this.cantCuotas = cantCuotas;
    }

    public abstract float calcularVenta();   

    public getCliente() {
        return this.cliente;
    }
    public getAuto() {
        return this.auto;
    }   
    public setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public setAuto(Auto auto) {
        this.auto = auto;
    }
    public setRecargo(float recargo) {
        this.recargo = recargo;
    }
    public getRecargo() {
        return this.recargo;
    }
    public getCantCuotas() {
        return this.cantCuotas;
    }
    public setCantCuotas(int cantCuotas) {
        this.cantCuotas = cantCuotas;
    }   
}