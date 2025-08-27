public class Correo {
    private String txt;
    private Contacto contacto;
    private boolean leído= false;



    public boolean getLeido(){
        return leído;
    }
    public boolean leerCorreo(){
        return leído=true;
    }
    public String getTxt(){
        return txt;
    }
    public Contacto geContacto(){
        return contacto;
    }
}
