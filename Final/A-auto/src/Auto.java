public  class Auto{
    private String marca;
    private int valor;


    public Auto(String marca, int valor){
        this.marca = marca;
        this.valor = valor;
    }

    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }   

    public int getValor(){ 
        return valor;    
    }
    public void setValor(int valor){
        this.valor = valor;
    }


}