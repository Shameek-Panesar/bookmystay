import java.util.*;
import java.util.stream.*;

class Bogie {
    String type;
    int capacity;

    Bogie(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }
}

public class UseCase10TrainConsist {
    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 50));
        bogies.add(new Bogie("AC Chair", 70));
        bogies.add(new Bogie("First Class", 80));
        bogies.add(new Bogie("Sleeper", 60));

        // ✅ UC10: Calculate total seats
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)        // take only capacity
                .reduce(0, Integer::sum);   // add all values

        // Display result
        System.out.println("Total Seating Capacity: " + totalSeats);
    }
}