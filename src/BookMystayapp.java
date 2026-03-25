import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        BookingQueue queue = new BookingQueue();
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        queue.addRequest(new Reservation("Satwik", "Single Room"));
        queue.addRequest(new Reservation("Rahul", "Single Room"));
        queue.addRequest(new Reservation("Anita", "Suite Room"));
        queue.addRequest(new Reservation("Kiran", "Double Room"));

        service.process(queue);
    }

    static class Reservation {
        private String guestName;
        private String roomType;

        public Reservation(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public String getGuestName() {
            return guestName;
        }

        public String getRoomType() {
            return roomType;
        }
    }

    static class BookingQueue {
        private Queue<Reservation> queue = new LinkedList<>();

        public void addRequest(Reservation r) {
            queue.offer(r);
        }

        public Reservation getNext() {
            return queue.poll();
        }

        public boolean isEmpty() {
            return queue.isEmpty();
        }
    }

    static class RoomInventory {
        private HashMap<String, Integer> availability = new HashMap<>();

        public RoomInventory() {
            availability.put("Single Room", 2);
            availability.put("Double Room", 1);
            availability.put("Suite Room", 1);
        }

        public int getAvailability(String type) {
            return availability.getOrDefault(type, 0);
        }

        public void reduce(String type) {
            availability.put(type, availability.get(type) - 1);
        }
    }

    static class BookingService {

        private RoomInventory inventory;
        private Set<String> allRoomIds = new HashSet<>();
        private HashMap<String, Set<String>> allocated = new HashMap<>();

        public BookingService(RoomInventory inventory) {
            this.inventory = inventory;
        }

        public void process(BookingQueue queue) {

            while (!queue.isEmpty()) {

                Reservation r = queue.getNext();
                String type = r.getRoomType();

                if (inventory.getAvailability(type) > 0) {

                    String roomId = generateId(type);

                    while (allRoomIds.contains(roomId)) {
                        roomId = generateId(type);
                    }

                    allRoomIds.add(roomId);

                    allocated
                            .computeIfAbsent(type, k -> new HashSet<>())
                            .add(roomId);

                    inventory.reduce(type);

                    System.out.println("Booking Confirmed:");
                    System.out.println("Guest: " + r.getGuestName());
                    System.out.println("Room Type: " + type);
                    System.out.println("Room ID: " + roomId);
                    System.out.println();

                } else {
                    System.out.println("No rooms available for " + r.getGuestName());
                    System.out.println();
                }
            }
        }

        private String generateId(String type) {
            return type.substring(0, 2).toUpperCase() + "-" + (int)(Math.random() * 1000);
        }
    }
}