public abstract class Pan {

    private Harina harina;
    private  Grano_Trigo grano;
    private Horno horno;
    
    public Pan(Harina harina){
        this.harina=harina;
        //this.grano=grano;
    }

    public abstract double amasar();

    public Grano_Trigo getGrano() {
        return grano;
    }
    public void setGrano(Grano_Trigo grano) {
        this.grano = grano;
    }
    public Harina getHarina() {
        return harina;
    }  
    public void setHarina(Harina harina) {
        this.harina = harina;
    }
    public Horno getHorno() {
        return horno;
    }
    public void setHorno(Horno horno) {
        this.horno = horno;
    }
}
