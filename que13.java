
import java.util.*;

public class que13 {
    public static void main(String[] args) {
        Iterable<String> vehicles =
            new ArrayList<>(Arrays.asList("Car", "Bike", "Bus"));

        for (String v : vehicles) {
            System.out.println(v);
        }
    }
}
