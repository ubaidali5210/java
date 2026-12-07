
import java.util.*;

public class que14 {
    public static void main(String[] args) {
        Collection<String> vehicles = new ArrayList<>();

        vehicles.add("Car");
        vehicles.add("Bike");
        vehicles.add("Bus");

        vehicles.remove("Bike");

        System.out.println(vehicles);
    }
}
