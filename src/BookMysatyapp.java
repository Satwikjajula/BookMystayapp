import java.util.HashMap;

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.displayInventory();

        inventory.updateAvailability("Single Room", -1);
        inventory.updateAvailability("Suite Room", +1);

        System.out.println("After Updates:\n");
        inventory.displayInventory();
    }

    static class RoomInventory {

        private HashMap<String, Integer> availability;

        public RoomInventory() {
            availability = new HashMap<>();

            availability.put("Single Room", 5);
            availability.put("Double Room", 3);
            availability.put("Suite Room", 2);
        }

        public int getAvailability(String roomType) {
            return availability.getOrDefault(roomType, 0);
        }

        public void updateAvailability(String roomType, int change) {
            int current = getAvailability(roomType);
            availability.put(roomType, current + change);
        }

        public void displayInventory() {
            System.out.println("Room Inventory:\n");

            for (String type : availability.keySet()) {
                System.out.println(type + " Available: " + availability.get(type));
            }

            System.out.println();
        }
    }
}

