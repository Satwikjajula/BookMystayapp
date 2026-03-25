import java.util.HashMap;


public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        SearchService searchService = new SearchService(inventory);

        searchService.searchAvailableRooms();
    }

    static class RoomInventory {

        private HashMap<String, Integer> availability;

        public RoomInventory() {
            availability = new HashMap<>();
            availability.put("Single Room", 5);
            availability.put("Double Room", 0); // Example unavailable
            availability.put("Suite Room", 2);
        }

        public int getAvailability(String roomType) {
            return availability.getOrDefault(roomType, 0);
        }

        public HashMap<String, Integer> getAllRooms() {
            return availability;
        }
    }

    static abstract class Room {
        String type;
        int beds;
        double price;

        public Room(String type, int beds, double price) {
            this.type = type;
            this.beds = beds;
            this.price = price;
        }

        public abstract String getDescription();
    }

    static class SingleRoom extends Room {
        public SingleRoom() {
            super("Single Room", 1, 1999);
        }

        public String getDescription() {
            return "Ideal for solo travelers";
        }
    }

    static class DoubleRoom extends Room {
        public DoubleRoom() {
            super("Double Room", 2, 3499);
        }

        public String getDescription() {
            return "Perfect for two guests";
        }
    }

    static class SuiteRoom extends Room {
        public SuiteRoom() {
            super("Suite Room", 3, 5999);
        }

        public String getDescription() {
            return "Luxury experience";
        }
    }

    static class SearchService {

        private RoomInventory inventory;

        public SearchService(RoomInventory inventory) {
            this.inventory = inventory;
        }

        public void searchAvailableRooms() {

            System.out.println("Available Rooms:\n");

            for (String type : inventory.getAllRooms().keySet()) {

                int available = inventory.getAvailability(type);

                if (available > 0) {

                    Room room = createRoom(type);

                    System.out.println("Room Type: " + room.type);
                    System.out.println("Beds: " + room.beds);
                    System.out.println("Price: ₹" + room.price);
                    System.out.println("Available: " + available);
                    System.out.println("Description: " + room.getDescription());
                    System.out.println();
                }
            }
        }

        private Room createRoom(String type) {
            switch (type) {
                case "Single Room":
                    return new SingleRoom();
                case "Double Room":
                    return new DoubleRoom();
                case "Suite Room":
                    return new SuiteRoom();
                default:
                    return null;
            }
        }
    }
}