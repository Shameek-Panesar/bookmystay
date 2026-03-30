import java.util.LinkedHashSet;
import java.util.Set;

public class UseCase5TrainConsist {

    public static void main(String[] args) {

        // Create LinkedHashSet to maintain order + uniqueness
        Set<String> trainFormation = new LinkedHashSet<>();

        // User adds bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add duplicate bogie
        trainFormation.add("Sleeper"); // Duplicate - will be ignored

        // Display final train formation
        System.out.println("=== Train Formation (Insertion Order Preserved) ===");

        for (String bogie : trainFormation) {
            System.out.println(bogie);
        }
    }
}