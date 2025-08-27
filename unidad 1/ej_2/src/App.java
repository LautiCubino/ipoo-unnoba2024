public class App {
		public static void main(String[] args) {
            Persona t = new Persona();
            
            CajaAhorro ca = new CajaAhorro();
            ca.setTitular(t);
            ca.realizarDeposito(20);
    }
}