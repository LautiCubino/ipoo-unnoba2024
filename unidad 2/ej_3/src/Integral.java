public class Integral extends Pan {

    public Integral(Harina harina,Grano_Trigo grano){
        super(harina,grano);
    }

    public Pan amasar(){
        return new Integral(getHarina(), getGrano());
    }
}
