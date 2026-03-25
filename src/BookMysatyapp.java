
public class BookMyStayApp {

    public static void main(String[] args) {

        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        display(single, singleAvailable);
        display(doubleRoom, doubleAvailable);
        display(suite, suiteAvailable);
    }
    static abstract class Room {
        private String type;
        private int beds;
        private double price;

        public Room(String type, int beds, double price) {
            this.type = type;
            this.beds = beds;
            this.price = price;
        }

        public String getType() { return type; }
        public int getBeds() { return beds; }
        public double getPrice() { return price; }

        public abstract String getDescription();
    }

    static class SingleRoom extends Room {
        public SingleRoom() {
            super("Single Room", 1, 1999.0);
        }

        public String getDescription() {
            return "Ideal for solo travelers.";
        }
    }

    static class DoubleRoom extends Room {
        public DoubleRoom() {
            super("Double Room", 2, 3499.0);
        }

        public String getDescription() {
            return "Comfortable for two guests.";
        }
    }


    static class SuiteRoom extends Room {
        public SuiteRoom() {
            super("Suite Room", 3, 5999.0);
        }

        public String getDescription() {
            return "Luxury suite with premium features.";
        }
    }

    public static void display(Room room, int availability) {
        System.out.println("Room Type: " + room.getType());
        System.out.println("Beds: " + room.getBeds());
        System.out.println("Price: ₹" + room.getPrice());
        System.out.println("Available: " + availability);
        System.out.println("Description: " + room.getDescription());
        System.out.println();
    }
}