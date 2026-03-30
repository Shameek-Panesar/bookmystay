public class RoomSearchService {

    /**
     * Displays available rooms along with their details and pricing.
     * This method performs read-only access to inventory and room data.
     */
    public void searchAvailableRooms(
            RoomInventory inventory,
            Room singleRoom,
            Room doubleRoom,
            Room suiteRoom) {

        System.out.println("=== Available Rooms ===");

        displayIfAvailable("Single Room", inventory.getAvailableCount("single"), singleRoom);
        displayIfAvailable("Double Room", inventory.getAvailableCount("double"), doubleRoom);
        displayIfAvailable("Suite Room", inventory.getAvailableCount("suite"), suiteRoom);
    }

    /**
     * Helper method to enforce validation and defensive checks
     */
    private void displayIfAvailable(String type, int count, Room room) {
        if (count > 0 && room != null) {
            System.out.println(type + " Available: " + count);
            System.out.println("Price: $" + room.getPrice());
            System.out.println("Amenities: " + room.getAmenities());
            System.out.println("---------------------------");
        }
    }
}