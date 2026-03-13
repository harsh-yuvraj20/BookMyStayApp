public class UseCase2RoomInitialization {

  static abstract class Room {

    String roomType;
    int beds;
    double price;

    Room(String roomType, int beds, double price) {
      this.roomType = roomType;
      this.beds = beds;
      this.price = price;
    }

    void displayDetails(boolean available) {
      System.out.println("Room Type: " + roomType);
      System.out.println("Beds: " + beds);
      System.out.println("Price per Night: $" + price);
      System.out.println("Available: " + available);
      System.out.println("-----------------------------");
    }
  }

  static class SingleRoom extends Room {

    SingleRoom() {
      super("Single Room", 1, 80);
    }
  }

  static class DoubleRoom extends Room {

    DoubleRoom() {
      super("Double Room", 2, 120);
    }
  }

  static class SuiteRoom extends Room {

    SuiteRoom() {
      super("Suite Room", 3, 250);
    }
  }

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v2.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    SingleRoom single = new SingleRoom();
    DoubleRoom dbl = new DoubleRoom();
    SuiteRoom suite = new SuiteRoom();

    boolean singleAvailable = true;
    boolean doubleAvailable = false;
    boolean suiteAvailable = true;

    single.displayDetails(singleAvailable);
    dbl.displayDetails(doubleAvailable);
    suite.displayDetails(suiteAvailable);
  }
}