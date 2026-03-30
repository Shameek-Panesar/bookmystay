import java.util.HashMap;
import java.util.Map;

public class UseCase6TrainConsist {

    public static void main(String[] args) {

        // Create HashMap to store bogie-capacity mapping
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // User adds bogie capacity details
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 60);
        bogieCapacityMap.put("First Class", 40);

        // Display bogie capacity details
        System.out.println("=== Bogie Capacity Details ===");

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            String bogie = entry.getKey();
            Integer capacity = entry.getValue();

            System.out.println("Bogie: " + bogie + " | Capacity: " + capacity);
        }
    }
}