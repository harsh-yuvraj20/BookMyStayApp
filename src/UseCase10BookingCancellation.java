import java.util.*;

class Reservation {

  String reservationId;
  String guestName;
  String roomType;
  String roomId;

  Reservation(String reservationId, String guestName, String roomType, String roomId) {
    this.reservationId = reservationId;
    this.guestName = guestName;
    this.roomType = roomType;
    this.roomId = roomId;
  }
}

class InventoryService {

  private Map<String, Integer> inventory;

  InventoryService() {
    inventory = new HashMap<>();
    inventory.put("Single Room", 2);
    inventory.put("Double Room", 1);
    inventory.put("Suite Room", 1);
  }

  void increment(String roomType) {
    inventory.put(roomType, inventory.get(roomType) + 1);
  }

  void displayInventory() {
    System.out.println("\nCurrent Inventory");
    for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
      System.out.println(entry.getKey() + " : " + entry.getValue());
    }
  }
}

class BookingHistory {

  private Map<String, Reservation> reservations;

  BookingHistory() {
    reservations = new HashMap<>();
  }

  void addReservation(Reservation r) {
    reservations.put(r.reservationId, r);
  }

  Reservation getReservation(String reservationId) {
    return reservations.get(reservationId);
  }

  void removeReservation(String reservationId) {
    reservations.remove(reservationId);
  }
}

class CancellationService {

  private BookingHistory history;
  private InventoryService inventory;
  private Stack<String> rollbackStack;

  CancellationService(BookingHistory history, InventoryService inventory) {
    this.history = history;
    this.inventory = inventory;
    rollbackStack = new Stack<>();
  }

  void cancelBooking(String reservationId) {

    Reservation r = history.getReservation(reservationId);

    if (r == null) {
      System.out.println("Cancellation failed: Reservation not found.");
      return;
    }

    rollbackStack.push(r.roomId);

    inventory.increment(r.roomType);

    history.removeReservation(reservationId);

    System.out.println("Booking cancelled for reservation ID: " + reservationId);
    System.out.println("Released Room ID: " + rollbackStack.peek());
  }
}

public class UseCase10BookingCancellation {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v10.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    InventoryService inventory = new InventoryService();
    BookingHistory history = new BookingHistory();

    Reservation r1 = new Reservation("RES201", "Alice", "Single Room", "SR1");

    history.addReservation(r1);

    CancellationService cancellationService = new CancellationService(history, inventory);

    cancellationService.cancelBooking("RES201");

    inventory.displayInventory();
  }
}