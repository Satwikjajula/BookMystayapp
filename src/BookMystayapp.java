import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingValidator validator = new BookingValidator(inventory);

        try {
            validator.validateBooking("Single Room", 1);
            System.out.println("Booking is valid\n");
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            validator.validateBooking("Luxury Room", 1);
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            validator.validateBooking("Suite Room", 5);
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static class InvalidBookingException extends Exception {
        public InvalidBookingException(String message) {
            super(message);
        }
    }

    static class RoomInventory {

        private Map<String, Integer> availability = new HashMap<>();

        public RoomInventory() {
            availability.put("Single Room", 2);
            availability.put("Double Room", 1);
            availability.put("Suite Room", 1);
        }

        public boolean isValidRoomType(String type) {
            return availability.containsKey(type);
        }

        public int getAvailableRooms(String type) {
            return availability.getOrDefault(type, 0);
        }
    }

    static class BookingValidator {

        private RoomInventory inventory;

        public BookingValidator(RoomInventory inventory) {
            this.inventory = inventory;
        }

        public void validateBooking(String roomType, int quantity)
                throws InvalidBookingException {

            if (!inventory.isValidRoomType(roomType)) {
                throw new InvalidBookingException("Invalid room type: " + roomType);
            }

            if (quantity <= 0) {
                throw new InvalidBookingException("Quantity must be greater than zero");
            }

            if (inventory.getAvailableRooms(roomType) < quantity) {
                throw new InvalidBookingException(
                        "Not enough rooms available for " + roomType
                );
            }
        }
    }
}