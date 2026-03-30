import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class UseCase7TrainConsist {

    // Bogie class with name and capacity fields
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() {
            return name;
        }

        public int getCapacity() {
            return capacity;
        }

        @Override
        public String toString() {
            return name + " (" + capacity + " seats)";
        }
    }

    public static void main(String[] args) {

        // Create a list to store bogies
        List<Bogie> bogies = new ArrayList<>();

        // Add passenger bogies with their capacities
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 40));

        // Sort bogies by capacity using Comparator and lambda
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        // Display sorted bogies
        System.out.println("=== Bogies Sorted by Capacity (Ascending) ===");
        for (Bogie bogie : bogies) {
            System.out.println(bogie);
        }
    }
}