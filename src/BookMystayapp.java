import java.util.*;

public class BookMyStayApp {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        history.addBooking(new Reservation("RES101", "Satwik", "Single Room"));
        history.addBooking(new Reservation("RES102", "Rahul", "Double Room"));
        history.addBooking(new Reservation("RES103", "Anita", "Suite Room"));

        history.displayHistory();

        reportService.generateReport(history.getAllBookings());
    }

    static class Reservation {
        private String reservationId;
        private String guestName;
        private String roomType;

        public Reservation(String reservationId, String guestName, String roomType) {
            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public String getReservationId() {
            return reservationId;
        }

        public String getGuestName() {
            return guestName;
        }

        public String getRoomType() {
            return roomType;
        }
    }

    static class BookingHistory {

        private List<Reservation> bookings = new ArrayList<>();

        public void addBooking(Reservation reservation) {
            bookings.add(reservation);
        }

        public List<Reservation> getAllBookings() {
            return bookings;
        }

        public void displayHistory() {
            System.out.println("Booking History:");

            for (Reservation r : bookings) {
                System.out.println(
                        r.getReservationId() + " | " +
                                r.getGuestName() + " | " +
                                r.getRoomType()
                );
            }
            System.out.println();
        }
    }

    static class BookingReportService {

        public void generateReport(List<Reservation> bookings) {

            System.out.println("Booking Report Summary:");

            Map<String, Integer> roomCount = new HashMap<>();

            for (Reservation r : bookings) {
                roomCount.put(
                        r.getRoomType(),
                        roomCount.getOrDefault(r.getRoomType(), 0) + 1
                );
            }

            for (String type : roomCount.keySet()) {
                System.out.println(type + " booked: " + roomCount.get(type));
            }
        }
    }
}