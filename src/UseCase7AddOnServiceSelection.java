import java.util.*;

class Service {

  String name;
  double price;

  Service(String name, double price) {
    this.name = name;
    this.price = price;
  }
}

class AddOnServiceManager {

  private Map<String, List<Service>> reservationServices;

  AddOnServiceManager() {
    reservationServices = new HashMap<>();
  }

  void addService(String reservationId, Service service) {

    reservationServices.putIfAbsent(reservationId, new ArrayList<>());
    reservationServices.get(reservationId).add(service);

    System.out.println(service.name + " added to reservation " + reservationId);
  }

  void displayServices(String reservationId) {

    List<Service> services = reservationServices.get(reservationId);

    if (services == null || services.isEmpty()) {
      System.out.println("No services selected for reservation " + reservationId);
      return;
    }

    double total = 0;

    System.out.println("\nServices for Reservation: " + reservationId);

    for (Service s : services) {
      System.out.println(s.name + " - $" + s.price);
      total += s.price;
    }

    System.out.println("Total Add-On Cost: $" + total);
    System.out.println("-----------------------------");
  }
}

public class UseCase7AddOnServiceSelection {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v7.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    String reservationId = "RES1001";

    AddOnServiceManager manager = new AddOnServiceManager();

    Service breakfast = new Service("Breakfast", 15);
    Service airportPickup = new Service("Airport Pickup", 40);
    Service spa = new Service("Spa Access", 60);

    manager.addService(reservationId, breakfast);
    manager.addService(reservationId, airportPickup);
    manager.addService(reservationId, spa);

    manager.displayServices(reservationId);
  }
}