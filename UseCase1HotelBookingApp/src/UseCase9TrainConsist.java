import java.util.*;
import java.util.stream.*;

class Bogie {
    String type;
    int capacity;

    Bogie(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    public String toString() {
        return "Capacity: " + capacity;
    }
}

public class UseCase9TrainConsist {
    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 50));
        bogies.add(new Bogie("AC Chair", 70));
        bogies.add(new Bogie("Sleeper", 60));
        bogies.add(new Bogie("First Class", 80));
        bogies.add(new Bogie("AC Chair", 75));

        // Group bogies by type
        Map<String, List<Bogie>> grouped = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        // Display grouped result
        System.out.println("Grouped Bogies:");

        for (String key : grouped.keySet()) {
            System.out.println("\n" + key + ":");
            for (Bogie b : grouped.get(key)) {
                System.out.println(b);
            }
        }
    }
}