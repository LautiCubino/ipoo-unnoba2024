public class Blanco extends Pan{

    public Blanco(Harina harina,Grano_Trigo grano){
        super(harina,grano);
    }

    public Pan amasar(){
        return new Blanco(getHarina(), getGrano());
    }
}
