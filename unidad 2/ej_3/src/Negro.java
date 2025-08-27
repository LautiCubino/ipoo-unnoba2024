public class Negro extends Pan{
    private  static double cantidadTrigo=0.85;
    private double grano;

    public Negro(Harina harina){
        super(harina);
        this.grano=calcularTrigo();
    }


    public double calcularTrigo(){
        return getGrano().getGranoCant()-(getGrano().getGranoCant()*cantidadTrigo);
    }

    public double calcularHarina(){
        return getHarina().getCant();
    }
    
    public double amasar(){
        return calcularTrigo()+calcularHarina();
    }

    public void reposar(int n){
        for(int i=0;i<=n;i++){
            if(i==n){
                System.out.println("Alarma: Ha finalizado el tiempo");
        }
    }
    }
}   

