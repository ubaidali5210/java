
import java.util.*;

public class que3 {
    public static void main(String[] args) {
        Vector<String> vehicles = new Vector<>();

        vehicles.add("Car");
        vehicles.add("Bike");
        vehicles.add("Bus");

        vehicles.remove("Bike");

        System.out.println(vehicles);
    }
}
