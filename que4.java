
import java.util.*;

public class que4 {
    public static void main(String[] args) {
        Stack<String> vehicles = new Stack<>();

        vehicles.push("Car");
        vehicles.push("Bike");
        vehicles.push("Bus");

        System.out.println(vehicles);
        System.out.println("Top: " + vehicles.peek());

        vehicles.pop();

        System.out.println(vehicles);
    }
}
