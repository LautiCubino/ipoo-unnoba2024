import java.util.ArrayList;
import java.util.List;

public class Cuenta {

    private List<Contacto>contactos=new ArrayList<Contacto>();
    private List<Correo>correos=new ArrayList<Correo>();
    private List<Correo>correos_leidos=new ArrayList<Correo>();
   


    public boolean leerCorreo(Correo unCorreo){
        correos_leidos.add(unCorreo);
        return unCorreo.leerCorreo();   
    }

 

    /* Cantidad de correos -> retorna la cantidad total de correos (recibidos +
    enviados)*/
    public int cantCorreos(){
        int total=0;
        for(Correo c: correos){
            total+=1;
        }
        return total;
    }
    /*● Cantidad de correos recibidos -> retorna la cantidad total de correos recibidos*/
    public int cantCorreosLeidos(){
        int total=0;
        for(Correo c: correos_leidos){
            total+=1;
        }
        return total;
    }
    /*● Cantidad de correos enviados -> retorna la cantidad total de correos enviados
    ● Cantidad de correos no leídos (solo de los recibidos) -> retorna la cantidad total
    de correos no leídos de la carpeta recibidos
    ● Cantidad de contactos - > retorna la cantidad total de contactos*/
    public int cantContactos(){
        int total=0;
        for(Contacto c: contactos){
            total+=1;
        }
        return total;
    }
    /*● AgregarCorreoRecibido(Correo unCorreo) -> Agrega un correo a la carpeta de
    recibidos*/
    public void recibirCorreo(Correo unCorreo){
        correos.add(unCorreo);   
    }
}
