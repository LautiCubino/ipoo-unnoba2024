public class Main {
    //public static void main(String[] args) {
        try {
            DataBag bag = new DataBag(5);
            Objeto obj1 = new Objeto();
            Objeto obj2 = new Objeto();

            bag.add(obj1);
            bag.add(obj2);

            System.out.println("Capacidad actual: " + bag.getCapacidad());

            bag.remove(obj1);
            System.out.println("Capacidad después de eliminar: " + bag.getCapacidad());

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }


