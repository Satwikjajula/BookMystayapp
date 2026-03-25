import java.io.*;
import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        PersistenceService service = new PersistenceService();

        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();

        history.addBooking(new Reservation("RES101", "Satwik", "Single Room"));
        history.addBooking(new Reservation("RES102", "Rahul", "Double Room"));

        service.saveData(inventory, history);

        System.out.println("Data saved successfully.\n");

        inventory = null;
        history = null;

        SystemState restored = service.loadData();

        if (restored != null) {
            System.out.println("Data restored successfully.\n");

            restored.inventory.display();
            restored.history.display();
        } else {
            System.out.println("No data found or failed to restore.");
        }
    }

    static class Reservation implements Serializable {
        private String id;
        private String guest;
        private String roomType;

        public Reservation(String id, String guest, String roomType) {
            this.id = id;
            this.guest = guest;
            this.roomType = roomType;
        }

        public String toString() {
            return id + " | " + guest + " | " + roomType;
        }
    }

    static class RoomInventory implements Serializable {
        private Map<String, Integer> availability = new HashMap<>();

        public RoomInventory() {
            availability.put("Single Room", 2);
            availability.put("Double Room", 1);
            availability.put("Suite Room", 1);
        }

        public void display() {
            System.out.println("Inventory: " + availability);
        }
    }

    static class BookingHistory implements Serializable {
        private List<Reservation> bookings = new ArrayList<>();

        public void addBooking(Reservation r) {
            bookings.add(r);
        }

        public void display() {
            System.out.println("Booking History:");
            for (Reservation r : bookings) {
                System.out.println(r);
            }
        }
    }

    static class SystemState implements Serializable {
        RoomInventory inventory;
        BookingHistory history;

        public SystemState(RoomInventory inventory, BookingHistory history) {
            this.inventory = inventory;
            this.history = history;
        }
    }

    static class PersistenceService {

        private static final String FILE_NAME = "system_data.ser";

        public void saveData(RoomInventory inventory, BookingHistory history) {
            try (ObjectOutputStream out =
                         new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

                SystemState state = new SystemState(inventory, history);
                out.writeObject(state);

            } catch (IOException e) {
                System.out.println("Error saving data: " + e.getMessage());
            }
        }

        public SystemState loadData() {
            try (ObjectInputStream in =
                         new ObjectInputStream(new FileInputStream(FILE_NAME))) {

                return (SystemState) in.readObject();

            } catch (IOException | ClassNotFoundException e) {
                return null; // graceful failure
            }
        }
    }
}