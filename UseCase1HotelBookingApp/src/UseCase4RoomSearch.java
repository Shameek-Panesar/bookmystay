public class UseCase4RoomSearch {

    public static void main(String[] args) {

        // Setup inventory (state holder)
        RoomInventory inventory = new RoomInventory();
        inventory.setRoomCount("single", 3);
        inventory.setRoomCount("double", 0);
        inventory.setRoomCount("suite", 2);

        // Setup room domain objects
        Room singleRoom = new Room("Single", 100, "WiFi, TV");
        Room doubleRoom = new Room("Double", 150, "WiFi, TV, Mini Bar");
        Room suiteRoom = new Room("Suite", 250, "WiFi, TV, Mini Bar, Jacuzzi");

        // Search service (read-only)
        RoomSearchService searchService = new RoomSearchService();

        // Guest initiates search
        searchService.searchAvailableRooms(
                inventory,
                singleRoom,
                doubleRoom,
                suiteRoom
        );
    }
}