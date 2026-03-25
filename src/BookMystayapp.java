import java.util.LinkedList;
import java.util.Queue;


public class BookMyStayApp {

    public static void main(String[] args) {

        BookingQueue bookingQueue = new BookingQueue();

        bookingQueue.addRequest(new Reservation("Satwik", "Single Room"));
        bookingQueue.addRequest(new Reservation("Rahul", "Double Room"));
        bookingQueue.addRequest(new Reservation("Anita", "Suite Room"));

        bookingQueue.displayQueue();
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

        private Queue<Reservation> queue;

        public BookingQueue() {
            queue = new LinkedList<>();
        }

        public void addRequest(Reservation reservation) {
            queue.offer(reservation);
            System.out.println("Request added for " + reservation.getGuestName());
        }

        public void displayQueue() {

            System.out.println("\nBooking Request Queue:\n");

            for (Reservation r : queue) {
                System.out.println("Guest: " + r.getGuestName());
                System.out.println("Requested Room: " + r.getRoomType());
                System.out.println();
            }
        }
    }
}