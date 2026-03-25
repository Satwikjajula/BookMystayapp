import java.util.*;


public class BookMyStayApp {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        String res1 = "RES101";
        String res2 = "RES102";

        manager.addService(res1, new Service("Breakfast", 200));
        manager.addService(res1, new Service("Airport Pickup", 500));
        manager.addService(res2, new Service("Extra Bed", 300));

        manager.displayServices(res1);
        manager.displayServices(res2);
    }

    static class Service {
        private String name;
        private double cost;

        public Service(String name, double cost) {
            this.name = name;
            this.cost = cost;
        }

        public String getName() {
            return name;
        }

        public double getCost() {
            return cost;
        }
    }

    static class AddOnServiceManager {

        private Map<String, List<Service>> serviceMap = new HashMap<>();

        public void addService(String reservationId, Service service) {

            serviceMap
                    .computeIfAbsent(reservationId, k -> new ArrayList<>())
                    .add(service);
        }

        public void displayServices(String reservationId) {

            List<Service> services = serviceMap.get(reservationId);

            if (services == null || services.isEmpty()) {
                System.out.println("No services for Reservation: " + reservationId);
                return;
            }

            double total = 0;

            System.out.println("Services for Reservation: " + reservationId);

            for (Service s : services) {
                System.out.println("- " + s.getName() + " : ₹" + s.getCost());
                total += s.getCost();
            }

            System.out.println("Total Add-On Cost: ₹" + total);
            System.out.println();
        }
    }
}