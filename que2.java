
import java.util.*;

public class que2 {
    public static void main(String[] args) {
        LinkedList<String> vehicles = new LinkedList<>();

        vehicles.add("Car");
        vehicles.add("Bike");
        vehicles.add("Truck");

        vehicles.addFirst("Bus");
        vehicles.addLast("Train");

        System.out.println(vehicles);
    }
}
