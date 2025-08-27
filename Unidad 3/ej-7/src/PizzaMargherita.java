public class PizzaMargherita implements PizzaBuilder {

    private String tipoDeMasa;
    private String salsa;
    private String queso;

    public void seleccionarMasa(String masa){
        tipoDeMasa=masa;
    }
    void agregarSalsa(String salsa){
        this.salsa=salsa;
    }
    void ponerQueso(String queso){
        this.queso=queso;
    }

    public Pizza hacerPizza(){
        return new Pizza(tipoDeMasa, salsa, queso)
    }
    
}
