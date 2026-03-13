import java.util.HashMap;

abstract class Room {

  String type;
  double price;

  Room(String type, double price) {
    this.type = type;
    this.price = price;
  }

  void displayDetails(int available) {
    System.out.println("Room Type: " + type);
    System.out.println("Price: $" + price);
    System.out.println("Available Rooms: " + available);
    System.out.println("----------------------------");
  }
}

class SingleRoom extends Room {
  SingleRoom() {
    super("Single Room", 80);
  }
}

class DoubleRoom extends Room {
  DoubleRoom() {
    super("Double Room", 120);
  }
}

class SuiteRoom extends Room {
  SuiteRoom() {
    super("Suite Room", 250);
  }
}

class RoomInventory {

  private HashMap<String, Integer> inventory;

  RoomInventory() {
    inventory = new HashMap<>();
    inventory.put("Single Room", 5);
    inventory.put("Double Room", 0);
    inventory.put("Suite Room", 2);
  }

  int getAvailability(String roomType) {
    return inventory.getOrDefault(roomType, 0);
  }
}

class SearchService {

  private RoomInventory inventory;

  SearchService(RoomInventory inventory) {
    this.inventory = inventory;
  }

  void searchRooms() {

    Room single = new SingleRoom();
    Room dbl = new DoubleRoom();
    Room suite = new SuiteRoom();

    int singleAvailable = inventory.getAvailability("Single Room");
    int doubleAvailable = inventory.getAvailability("Double Room");
    int suiteAvailable = inventory.getAvailability("Suite Room");

    System.out.println("Available Room Options\n");

    if (singleAvailable > 0) {
      single.displayDetails(singleAvailable);
    }

    if (doubleAvailable > 0) {
      dbl.displayDetails(doubleAvailable);
    }

    if (suiteAvailable > 0) {
      suite.displayDetails(suiteAvailable);
    }
  }
}

public class UseCase4RoomSearch {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v4.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    RoomInventory inventory = new RoomInventory();
    SearchService searchService = new SearchService(inventory);

    searchService.searchRooms();
  }
}