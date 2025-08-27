public class Auto implements Vehiculo {

    private int velocidad;


    public Auto(){
        this.velocidad=0;
    }

    public void acelerar(){
        return velocidad++;
    }

    public void detener(){
        return velocidad--;
    }


    public int getVelocidad() {
        return velocidad;
    }

}
