
import java.util.*;

public class que5 {
    public static void main(String[] args) {
        Queue<String> vehicles = new LinkedList<>();

        vehicles.add("Car");
        vehicles.add("Bus");
        vehicles.add("Train");

        System.out.println(vehicles);

        vehicles.poll();

        System.out.println(vehicles);
    }
}
