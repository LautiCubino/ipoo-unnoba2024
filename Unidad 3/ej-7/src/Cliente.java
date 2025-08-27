public class Cliente {
    public static void main(String[] args){
        PizzaBuilder builder = new PizzaMargheritaBuilder();
        builder.setTipoDeMasa("Delgada");
        builder.setSalsa("Tomate");
        builder.setQueso("Mozzarella");
        Pizza pizzaMargherita = builder.construirPizza();
        System.out.println(pizzaMargherita);
    }
}
