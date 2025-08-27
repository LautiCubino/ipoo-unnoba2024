public class Colectivo {

    private Chofer chofer;
    private int km;
    private int pasajeros_max;

    public int kmTotales(){
        return getKm();
    }

    public boolean confirmar_Viaje(int pasajeros, int km){
        if (pasajeros<pasajeros_max){
            this.km+=km;
            return true;
        }
        return false;
       }


    public int getPasajeros_max() {
        return pasajeros_max;
    }
    public void setPasajeros_max(int pasajeros_max) {
        this.pasajeros_max = pasajeros_max;
    }
    public int getKm() {
        return km;
    }
    public void setKm(int k) {
        km = k;
    }
    public Chofer getChofer() {
        return chofer;
    }
    public void setChofer(Chofer chofer) {
        this.chofer = chofer;
    }
}
