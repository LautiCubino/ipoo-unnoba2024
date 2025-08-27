public class ReproductorMultimedia implements VideoClip {
    private String estado;
    private boolean reproduciendo=false;
    private boolean pausado=true;  
    private int vecesReproducido=0;
    
    @Override
    public void reproducir() {
        if(estado=="privado"){
            throw new ExceptionPrivado(estado);
        }
        reproduciendo=true;
        pausado=false;
    }

    @Override  
    public void pausar() {
        reproduciendo=false;
        pausado=true;
    }

    @Override
    public void bucle(int n)throws Excepcion0 {
        if(n==0){
            throw new Exception0(x)
        }
        while (vecesReproducido<=n){ {
            reproduciendo=true;
            pausado=false;
            vecesReproducido++;
        }
    }
    
}
