
import java.util.*;

public class que6 {
    public static void main(String[] args) {
        PriorityQueue<String> vehicles = new PriorityQueue<>();

        vehicles.add("Car");
        vehicles.add("Bus");
        vehicles.add("Bike");

        System.out.println(vehicles);

        System.out.println(vehicles.peek());
        vehicles.poll();

        System.out.println(vehicles);
    }
}
