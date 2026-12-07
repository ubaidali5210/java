
import java.util.*;

public class que7 {
    public static void main(String[] args) {
        Deque<String> vehicles = new LinkedList<>();

        vehicles.addFirst("Car");
        vehicles.addLast("Bus");
        vehicles.addFirst("Bike");

        System.out.println(vehicles);

        vehicles.removeFirst();
        vehicles.removeLast();

        System.out.println(vehicles);
    }
}
