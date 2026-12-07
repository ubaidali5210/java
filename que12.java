
import java.util.*;

public class que12 {
    public static void main(String[] args) {
        TreeSet<String> vehicles = new TreeSet<>();

        vehicles.add("Car");
        vehicles.add("Bike");
        vehicles.add("Bus");

        System.out.println(vehicles);

        vehicles.remove("Bus");

        System.out.println(vehicles);
    }
}
