
import java.util.*;

public class que8 {
    public static void main(String[] args) {
        ArrayDeque<String> vehicles = new ArrayDeque<>();

        vehicles.add("Car");
        vehicles.add("Bus");
        vehicles.add("Train");

        vehicles.addFirst("Bike");

        System.out.println(vehicles);

        vehicles.removeLast();

        System.out.println(vehicles);
    }
}
