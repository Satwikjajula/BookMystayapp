import java.util.*;

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingQueue bookingQueue = new BookingQueue();
        BookingService bookingService = new BookingService(inventory);

        bookingQueue.addRequest(new Reservation("Satwik", "Single Room"));
        bookingQueue.addRequest(new Reservation("Rahul", "Single Room"));
        bookingQueue.addRequest(new Reservation("Anita", "Suite Room"));
        bookingQueue.addRequest(new Reservation("Kiran", "Double Room"));

        bookingService.processBookings(bookingQueue);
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

        public Reservation getNextRequest() {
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

        public void decreaseRoom(String type) {
            availability.put(type, availability.get(type) - 1);
        }
    }

    static class BookingService {

        private RoomInventory inventory;

        private HashMap<String, Set<String>> allocatedRooms = new HashMap<>();

        private Set<String> allRoomIds = new HashSet<>();

        public BookingService(RoomInventory inventory) {
            this.inventory = inventory;
        }

        public void processBookings(BookingQueue queue) {

            while (!queue.isEmpty()) {

                Reservation r = queue.getNextRequest();
                String type = r.getRoomType();

                System.out.println("Processing: " + r.getGuestName());

                if (inventory.getAvailability(type) > 0) {

                    String roomId = generateRoomId(type);

                    // Ensure uniqueness
                    while (allRoomIds.contains(roomId)) {
                        roomId = generateRoomId(type);
                    }

                    allRoomIds.add(roomId);

                    allocatedRooms
                            .computeIfAbsent(type, k -> new HashSet<>())
                            .add(roomId);


                    inventory.decreaseRoom(type);

                    System.out.println("Booking Confirmed!");
                    System.out.println("Guest: " + r.getGuestName());
                    System.out.println("Room Type: " + type);
                    System.out.println("Room ID: " + roomId);
                    System.out.println();

                } else {
                    System.out.println("Booking Failed (No Availability) for "
                            + r.getGuestName());
                    System.out.println();
                }
            }
        }

        private String generateRoomId(String type) {
            return type.substring(0, 2).toUpperCase() + "-" + (int)(Math.random() * 1000);
        }
    }
}