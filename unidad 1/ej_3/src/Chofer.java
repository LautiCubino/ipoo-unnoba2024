public class Chofer {

    private String nombre;
    private int id;
    private Colectivo cole;

   
    /*public Chofer(Colectivo cole, String v, int id) { //constructor
		super();
		this.cole = cole;
        this.nombre= v;
        this.id=id;
    } */

    


    public Colectivo getCole() {
        return cole;
    }
    public void setCole(Colectivo cole) {
        this.cole = cole;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String v) {
        this.nombre = v;
    }   
}
