import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService(inventory);

        service.addBooking("RES101", "Single Room", "SR-101");
        service.addBooking("RES102", "Double Room", "DR-201");

        service.cancelBooking("RES101");

        service.cancelBooking("RES101");
    }

    static class RoomInventory {

        private Map<String, Integer> availability = new HashMap<>();

        public RoomInventory() {
            availability.put("Single Room", 1);
            availability.put("Double Room", 1);
            availability.put("Suite Room", 0);
        }

        public void increase(String type) {
            availability.put(type, availability.getOrDefault(type, 0) + 1);
        }

        public void display() {
            System.out.println("Current Inventory: " + availability);
        }
    }

    static class CancellationService {

        private RoomInventory inventory;

        private Map<String, String> bookingMap = new HashMap<>();


        private Map<String, String> roomMap = new HashMap<>();

        private Stack<String> rollbackStack = new Stack<>();

        public CancellationService(RoomInventory inventory) {
            this.inventory = inventory;
        }

        public void addBooking(String resId, String type, String roomId) {
            bookingMap.put(resId, type);
            roomMap.put(resId, roomId);
        }

        public void cancelBooking(String resId) {

            if (!bookingMap.containsKey(resId)) {
                System.out.println("Cancellation Failed: Invalid Reservation ID " + resId);
                return;
            }

            String type = bookingMap.get(resId);
            String roomId = roomMap.get(resId);


            rollbackStack.push(roomId);


            inventory.increase(type);

            bookingMap.remove(resId);
            roomMap.remove(resId);

            System.out.println("Booking Cancelled Successfully:");
            System.out.println("Reservation ID: " + resId);
            System.out.println("Released Room ID: " + roomId);
            System.out.println();

            inventory.display();
        }
    }
}