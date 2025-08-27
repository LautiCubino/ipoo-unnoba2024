public class Dividir {



    public int Dividir(int a, int b) throws Excepcion0, ExcepcionError {
        if(b==0){
            throw new Excepcion0(a,b);
        }
        if (a==0){
            throw new ExcepcionError(a, b)
        }
        else{return a / b;}
    }

}
