public class Simple implements Producto {
    private float precio;
    private int stock;

    public Simple(float precio, int stock){
        this.precio=precio;
        this.stock=stock;
    }


    public float getPecio(){
        return precio;
    }
    public void setPrecio(float p){
        this.precio=p;
    }
    public int getStock(){
        return stock;
    }
    public void setStock(int s){
        this.stock=s;
    }
}
