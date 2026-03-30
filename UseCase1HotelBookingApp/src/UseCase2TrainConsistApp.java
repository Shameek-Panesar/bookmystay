import java.util.ArrayList;

public class UseCase2TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        ArrayList<String> bogies = new ArrayList<>();

        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        System.out.println("After adding bogies: " + bogies);

        bogies.remove("AC Chair");

        System.out.println("After removing AC Chair: " + bogies);

        if (bogies.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists");
        } else {
            System.out.println("Sleeper bogie does not exist");
        }

        System.out.println("Final train consist: " + bogies);
    }
}