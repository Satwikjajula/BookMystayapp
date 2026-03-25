import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingQueue queue = new BookingQueue();

        queue.addRequest(new Reservation("Satwik", "Single Room"));
        queue.addRequest(new Reservation("Rahul", "Single Room"));
        queue.addRequest(new Reservation("Anita", "Double Room"));
        queue.addRequest(new Reservation("Kiran", "Suite Room"));


        Thread t1 = new Thread(new BookingProcessor(queue, inventory), "Thread-1");
        Thread t2 = new Thread(new BookingProcessor(queue, inventory), "Thread-2");

        t1.start();
        t2.start();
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

        public synchronized void addRequest(Reservation r) {
            queue.offer(r);
        }

        public synchronized Reservation getRequest() {
            return queue.poll();
        }
    }

    static class RoomInventory {

        private Map<String, Integer> availability = new HashMap<>();

        public RoomInventory() {
            availability.put("Single Room", 2);
            availability.put("Double Room", 1);
            availability.put("Suite Room", 1);
        }

        public synchronized boolean bookRoom(String type) {

            int count = availability.getOrDefault(type, 0);

            if (count > 0) {
                availability.put(type, count - 1);
                return true;
            }
            return false;
        }
    }


    static class BookingProcessor implements Runnable {

        private BookingQueue queue;
        private RoomInventory inventory;

        public BookingProcessor(BookingQueue queue, RoomInventory inventory) {
            this.queue = queue;
            this.inventory = inventory;
        }

        @Override
        public void run() {

            while (true) {

                Reservation r = queue.getRequest();

                if (r == null) break;

                synchronized (inventory) {

                    if (inventory.bookRoom(r.getRoomType())) {
                        System.out.println(Thread.currentThread().getName()
                                + " booked for " + r.getGuestName()
                                + " (" + r.getRoomType() + ")");
                    } else {
                        System.out.println(Thread.currentThread().getName()
                                + " failed for " + r.getGuestName()
                                + " (" + r.getRoomType() + ")");
                    }
                }
            }
        }
    }
}